package com.pricing.repository;

import com.pricing.model.PartPrice;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PartPriceRepository extends JpaRepository<PartPrice, Long> {

    @Query("""
    SELECT pp FROM PartPrice pp
    WHERE pp.part.id = :partId
    ORDER BY pp.effectiveFrom DESC
    """)
    List<PartPrice> findLatestPrice(@Param("partId") Long partId);
}