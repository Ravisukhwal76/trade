package com.trade.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

// RewardEvent.java
@Entity
@Table(name = "reward_events", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"idempotencyKey"})
})
@AllArgsConstructor
@Data
@NoArgsConstructor
public class RewardEvent {
    @Id
    @GeneratedValue
    private UUID rewardId;

    private UUID userId;

    private String symbol;

    @Column(precision = 24, scale = 6)
    private BigDecimal quantity;

    private Instant rewardTimestamp;

    @Column(precision = 18, scale = 4)
    private BigDecimal executionPriceInr;

    @Column(precision = 18, scale = 4)
    private BigDecimal executionInrAmount;

    @Column(precision = 18, scale = 4)
    private BigDecimal feesInr;

    @Column(precision = 18, scale = 4)
    private BigDecimal totalInrOutflow;

    private String source;

    private String notes;

    private String idempotencyKey;

    private Instant createdAt = Instant.now();
}
