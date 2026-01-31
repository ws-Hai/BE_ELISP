package com.example.BKENDelitesport.Repo;

import com.example.BKENDelitesport.Model.Product;
import com.example.BKENDelitesport.dto.ReqProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RPproduct extends JpaRepository<Product, Long> {

    Optional<Product> findByProductCode(String productCode);

    boolean existsByProductCode(String productCode);

    void deleteByProductCode(String productCode);

    @Query("""
    SELECT new com.example.BKENDelitesport.dto.ReqProduct(
        p.id,
        p.name,
        p.description,
        b.name,
        c.name,
        MIN(v.price),
        d.id,
        d.discount_type,
        d.discountValue,
        img.imageUrl
    )
    FROM Product p
    JOIN p.brand b
    JOIN p.category c
    LEFT JOIN p.variants v
    LEFT JOIN p.discounts d
    LEFT JOIN p.images img ON img.isPrimary = true
    GROUP BY
        p.id, p.name, p.description,
        b.name, c.name,
        d.id, d.discount_type, d.discountValue,
        img.imageUrl
""")
    List<ReqProduct> findHomepageProducts();

}
