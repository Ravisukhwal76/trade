package com.trade.repository;

import com.trade.entity.RewardEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RewardEventRepository extends JpaRepository<RewardEvent, UUID> {
    Optional<RewardEvent> findByIdempotencyKey(String idempotencyKey);

    List<RewardEvent> findByUserIdAndRewardTimestampBetween(
            UUID userId, Instant start, Instant end);
}
