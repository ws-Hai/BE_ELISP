package com.example.BKENDelitesport.Service;

import com.example.BKENDelitesport.Model.Product;
import com.example.BKENDelitesport.Model.ProductImage;
import com.example.BKENDelitesport.Repo.RPproduct;
import com.example.BKENDelitesport.Repo.RPproductImage;
import com.example.BKENDelitesport.dto.ReqProductImage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SVproductImage {

    private final RPproduct productRepo;
    private final RPproductImage imageRepo;

    public ProductImage addImage(ReqProductImage req) {

        Product product = productRepo.findByProductCode( req.getProductCode())
                .orElseThrow(() -> new RuntimeException("Product not found !!! XD"));

        ProductImage img = new ProductImage();
        img.setProduct(product);
        img.setImageUrl(req.getImageUrl());
        img.setIsPrimary(Boolean.TRUE.equals(req.getIsPrimary()));
        img.setSortOrder(req.getSortOrder() != null ? req.getSortOrder() : 0);

        return imageRepo.save(img);
    }
}
