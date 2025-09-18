package com.trade.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "price_quotes")
@IdClass(PriceQuoteId.class)
public class PriceQuote {
    @Id
    private String symbol;

    @Id
    private Instant quoteTime;

    @Column(precision = 18, scale = 4)
    private BigDecimal priceInr;

    private String source;
    private boolean isStale;
}

