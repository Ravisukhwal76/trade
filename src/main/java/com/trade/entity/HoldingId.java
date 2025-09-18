package com.trade.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

@Data
public class HoldingId implements Serializable {
    private UUID userId;
    private String symbol;
}
