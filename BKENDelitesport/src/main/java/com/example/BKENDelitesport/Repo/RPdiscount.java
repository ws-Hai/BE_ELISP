package com.example.BKENDelitesport.Repo;

import com.example.BKENDelitesport.Model.Discount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RPdiscount extends JpaRepository<Discount, Long> {

        @Query("""
        SELECT d FROM Discount d
        WHERE d.isActive = true
        AND (d.startDate IS NULL OR d.startDate <= CURRENT_TIMESTAMP)
        AND (d.endDate IS NULL OR d.endDate >= CURRENT_TIMESTAMP)
    """)
        List<Discount> findActiveDiscounts();

    Optional<Discount> findByCode(String code);
}

