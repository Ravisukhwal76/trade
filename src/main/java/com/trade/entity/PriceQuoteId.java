package com.trade.entity;

import java.io.Serializable;
import java.time.Instant;

public class PriceQuoteId implements Serializable {
    private String symbol;
    private Instant quoteTime;
}
