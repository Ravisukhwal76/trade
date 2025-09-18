package com.trade.service;

import java.math.BigDecimal;

public interface PriceService {
    BigDecimal getExecutionPrice(String symbol);

    BigDecimal calculateFees(BigDecimal executionAmount);

    BigDecimal getLatestPrice(String symbol);
}
