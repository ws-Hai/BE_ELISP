package com.example.BKENDelitesport.Service;

import com.example.BKENDelitesport.Model.Discount;
import com.example.BKENDelitesport.Model.Product;
import com.example.BKENDelitesport.Repo.RPdiscount;
import com.example.BKENDelitesport.Repo.RPproduct;
import com.example.BKENDelitesport.dto.ReqRMdiscount;
import com.example.BKENDelitesport.dto.Reqdiscount;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SVproductDiscount {

    private final RPproduct productRepo;
    private final RPdiscount discountRepo;

    // ATTACH
    public void attachDiscount(Reqdiscount req) {

        Product product = productRepo.findByProductCode(req.getProductCode())
                .orElseThrow(() -> new RuntimeException("Product not found !!! XD"));

        Discount discount = discountRepo.findByCode(req.getDiscountCode())
                .orElseThrow(() -> new RuntimeException("Discount not found !!! XD"));

        if (!discount.isActive()) {
            throw new RuntimeException("Discount is inactive !!! XD");
        }

        if (!product.getDiscounts().contains(discount)) {
            product.getDiscounts().add(discount);
            productRepo.save(product);
        }
    }

    public void removeDiscount(ReqRMdiscount req) {

        Product product = productRepo.findByProductCode(req.getProductCode())
                .orElseThrow(() -> new RuntimeException("Product not found !!! XD"));

        Discount discount = discountRepo.findByCode(req.getDiscountCode())
                .orElseThrow(() -> new RuntimeException("Discount not found !!! XD"));

        product.getDiscounts().remove(discount);
        productRepo.save(product);
    }
}
