package com.trade.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@AllArgsConstructor
@Data
public class PortfolioItem {
    private String symbol;
    private BigDecimal shares;
    private BigDecimal currentPrice;
    private BigDecimal inrValue;
}