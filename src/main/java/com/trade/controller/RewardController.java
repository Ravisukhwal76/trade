package com.trade.controller;

import com.trade.dto.PortfolioItem;
import com.trade.dto.PortfolioResponse;
import com.trade.dto.RewardRequest;
import com.trade.entity.Holding;
import com.trade.entity.RewardEvent;
import com.trade.repository.HoldingRepository;
import com.trade.repository.RewardEventRepository;
import com.trade.service.PriceService;
import com.trade.service.RewardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class RewardController {

    private final RewardService rewardService;
    private final RewardEventRepository rewardRepo;
    private final HoldingRepository holdingRepo;
    private final PriceService priceService;

    public RewardController(RewardService rewardService,
                            RewardEventRepository rewardRepo,
                            HoldingRepository holdingRepo,
                            PriceService priceService) {
        this.rewardService = rewardService;
        this.rewardRepo = rewardRepo;
        this.holdingRepo = holdingRepo;
        this.priceService = priceService;
    }

    @PostMapping("/reward")
    public ResponseEntity<?> rewardUser(@RequestBody RewardRequest req,
                                        @RequestHeader("Idempotency-Key") String key) {
        RewardEvent event = rewardService.rewardUser(
                req.getUserId(), req.getSymbol(), req.getQuantity(),
                req.getRewardTimestamp(), req.getSource(), req.getNotes(), key);

        return ResponseEntity.status(HttpStatus.CREATED).body(event);
    }

    @GetMapping("/today-stocks/{userId}")
    public List<RewardEvent> getTodayRewards(@PathVariable UUID userId) {
        Instant start = LocalDate.now(ZoneOffset.UTC).atStartOfDay().toInstant(ZoneOffset.UTC);
        Instant end = start.plus(1, ChronoUnit.DAYS);
        return rewardRepo.findByUserIdAndRewardTimestampBetween(userId, start, end);
    }

    @GetMapping("/portfolio/{userId}")
    public PortfolioResponse getPortfolio(@PathVariable UUID userId) {
        List<Holding> holdings = holdingRepo.findByUserId(userId);
        List<PortfolioItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (Holding h : holdings) {
            BigDecimal price = priceService.getLatestPrice(h.getSymbol());
            BigDecimal value = price.multiply(h.getShares());
            total = total.add(value);
            items.add(new PortfolioItem(h.getSymbol(), h.getShares(), price, value));
        }

        return new PortfolioResponse(userId, items, total, Instant.now());
    }
}

