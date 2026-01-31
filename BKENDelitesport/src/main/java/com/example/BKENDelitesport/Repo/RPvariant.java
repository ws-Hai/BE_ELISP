package com.example.BKENDelitesport.Repo;

import com.example.BKENDelitesport.Model.Color;
import com.example.BKENDelitesport.Model.Product;
import com.example.BKENDelitesport.Model.ProductVariants;


import com.example.BKENDelitesport.Model.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RPvariant extends JpaRepository<ProductVariants, Long> {

    boolean existsByProductAndSizeAndColor(Product product, Size size, Color color);
    List<ProductVariants> findByProduct(Product product);
}
