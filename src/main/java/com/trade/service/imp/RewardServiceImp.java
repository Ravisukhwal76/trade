package com.trade.service.imp;

import com.trade.entity.Holding;
import com.trade.entity.HoldingId;
import com.trade.entity.RewardEvent;
import com.trade.repository.HoldingRepository;
import com.trade.repository.RewardEventRepository;
import com.trade.service.PriceService;
import com.trade.service.RewardService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.UUID;

@Service
public class RewardServiceImp implements RewardService {

    private final RewardEventRepository rewardRepo;
    private final HoldingRepository holdingRepo;
    private final PriceService priceService; // wraps random/external service

    public RewardServiceImp(RewardEventRepository rewardRepo, HoldingRepository holdingRepo, PriceService priceService) {
        this.rewardRepo = rewardRepo;
        this.holdingRepo = holdingRepo;
        this.priceService = priceService;
    }

    @Transactional
    public RewardEvent rewardUser(UUID userId, String symbol, BigDecimal quantity,
                                  Instant rewardTimestamp, String source, String notes,
                                  String idempotencyKey) {

        // 1. Idempotency check
        return rewardRepo.findByIdempotencyKey(idempotencyKey)
                .orElseGet(() -> {
                    // 2. Fetch current price
                    BigDecimal price = priceService.getExecutionPrice(symbol);

                    BigDecimal executionAmount = price.multiply(quantity);
                    BigDecimal fees = priceService.calculateFees(executionAmount);
                    BigDecimal totalOutflow = executionAmount.add(fees);

                    // 3. Save reward event
                    RewardEvent event = new RewardEvent();
                    event.setUserId(userId);
                    event.setSymbol(symbol);
                    event.setQuantity(quantity);
                    event.setRewardTimestamp(rewardTimestamp);
                    event.setExecutionPriceInr(price);
                    event.setExecutionInrAmount(executionAmount);
                    event.setFeesInr(fees);
                    event.setTotalInrOutflow(totalOutflow);
                    event.setSource(source);
                    event.setNotes(notes);
                    event.setIdempotencyKey(idempotencyKey);

                    rewardRepo.save(event);

                    // 4. Update holdings
                    HoldingId hid = new HoldingId();
                    hid.setUserId(userId);
                    hid.setSymbol(symbol);

                    Holding holding = holdingRepo.findById(hid)
                            .orElseGet(() -> {
                                Holding h = new Holding();
                                h.setUserId(userId);
                                h.setSymbol(symbol);
                                h.setShares(BigDecimal.ZERO);
                                h.setAvgCostInr(BigDecimal.ZERO);
                                return h;
                            });

                    BigDecimal oldShares = holding.getShares();
                    BigDecimal oldCost = holding.getAvgCostInr();

                    BigDecimal newShares = oldShares.add(quantity);
                    BigDecimal newAvgCost = (oldShares.multiply(oldCost)
                            .add(quantity.multiply(price)))
                            .divide(newShares, RoundingMode.HALF_UP);

                    holding.setShares(newShares);
                    holding.setAvgCostInr(newAvgCost);
                    holding.setLastUpdated(Instant.now());
                    holdingRepo.save(holding);

                    return event;
                });
    }
}
