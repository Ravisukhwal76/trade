package com.trade.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Data
public class PortfolioResponse {
    private UUID userId;
    private List<PortfolioItem> holdings;
    private BigDecimal totalInr;
    private Instant asOf;
}