package com.trade.repository;

import com.trade.entity.PriceQuote;
import com.trade.entity.PriceQuoteId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PriceQuoteRepository extends JpaRepository<PriceQuote, PriceQuoteId> {
    Optional<PriceQuote> findTopBySymbolOrderByQuoteTimeDesc(String symbol);
}