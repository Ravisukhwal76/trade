package com.trade.repository;

import com.trade.entity.Holding;
import com.trade.entity.HoldingId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface HoldingRepository extends JpaRepository<Holding, HoldingId> {
    List<Holding> findByUserId(UUID userId);
}
