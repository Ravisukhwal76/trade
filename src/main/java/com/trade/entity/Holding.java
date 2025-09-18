package com.trade.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "holdings")
@IdClass(HoldingId.class)
@Data
public class Holding {
    @Id
    private UUID userId;

    @Id
    private String symbol;

    @Column(precision = 24, scale = 6)
    private BigDecimal shares;

    @Column(precision = 18, scale = 4)
    private BigDecimal avgCostInr;

    private Instant lastUpdated;

}

