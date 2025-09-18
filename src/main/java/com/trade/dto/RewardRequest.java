package com.trade.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RewardRequest {
    private UUID userId;
    private String symbol;
    private BigDecimal quantity;
    private Instant rewardTimestamp;
    private String source;
    private String notes;
}
