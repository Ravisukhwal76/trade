package com.trade.service.imp;

import com.trade.service.PriceService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

public class PriceServiceImp implements PriceService {

    private final Random random = new Random();

    public BigDecimal getExecutionPrice(String symbol) {
        // simulate execution price: random between 2000–4000
        return BigDecimal.valueOf(2000 + random.nextInt(2000))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateFees(BigDecimal amount) {
        // flat 0.1% brokerage + ₹10 fixed
        return amount.multiply(BigDecimal.valueOf(0.001))
                .add(BigDecimal.TEN)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getLatestPrice(String symbol) {
        return getExecutionPrice(symbol); // reuse for now
    }
}
