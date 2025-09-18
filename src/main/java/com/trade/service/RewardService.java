package com.trade.service;

import com.trade.entity.RewardEvent;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public interface RewardService {
    RewardEvent rewardUser(UUID userId, String symbol, BigDecimal quantity, Instant rewardTimestamp, String source, String notes, String key);
}
