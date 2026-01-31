package com.example.BKENDelitesport.Repo;

import com.example.BKENDelitesport.Model.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RPproductImage extends JpaRepository<ProductImage, Long> {

    List<ProductImage> findByProduct_ProductCode(String productCode);
}
