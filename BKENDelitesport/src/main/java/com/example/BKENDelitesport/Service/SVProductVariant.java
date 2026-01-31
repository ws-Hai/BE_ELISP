package com.example.BKENDelitesport.Service;

import com.example.BKENDelitesport.Model.*;
import com.example.BKENDelitesport.Repo.*;
import com.example.BKENDelitesport.dto.ReqProductVariant;
import com.example.BKENDelitesport.dto.ReqUPproductVariant;
import com.example.BKENDelitesport.dto.ReqVariant;
import com.example.BKENDelitesport.dto.ReqVproductVariant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SVProductVariant {

    private final RPproduct productRepo;
    private final RPvariant variantRepo;
    private final RPsize sizeRepo;
    private final RPcolor colorRepo;
    private final RPdiscount discountRepo;

    public List<ReqVproductVariant> getByProductId(Long productId) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found !!! XD"));

        return variantRepo.findByProduct(product)
                .stream()
                .map(v -> new ReqVproductVariant(
                        v.getId(),
                        v.getSize().getId(),
                        v.getSize().getSize(),
                        v.getSize().getName(),
                        v.getColor().getId(),
                        v.getColor().getName(),
                        v.getColor().getHexCode(),
                        v.getPrice(),
                        v.getStock()
                ))
                .toList();
    }


    public void createVariant(Long productId, ReqProductVariant req) {

        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found !!! XD"));

        Size size = sizeRepo.findById(req.getSizeId())
                .orElseThrow(() -> new RuntimeException("Size not found !!! XD"));

        Color color = colorRepo
                .findByNameAndHexCode(req.getColorName(), req.getHexCode())
                .orElseGet(() -> {
                    Color c = new Color();
                    c.setName(req.getColorName());
                    c.setHexCode(req.getHexCode());
                    return colorRepo.save(c);
                });


        ProductVariants variant = new ProductVariants();
        variant.setProduct(product);
        variant.setSize(size);
        variant.setColor(color);
        variant.setPrice(req.getPrice());
        variant.setStock(req.getStock());

        variantRepo.save(variant);
    }


    public void updateVariant(Long variantId, ReqUPproductVariant req) {

        ProductVariants variant = variantRepo.findById(variantId)
                .orElseThrow(() -> new RuntimeException("Variant not found"));

        if (req.getSizeId() != null) {
            Size size = sizeRepo.findById(req.getSizeId())
                    .orElseThrow(() -> new RuntimeException("Size not found"));
            variant.setSize(size);
        }

        if (req.getColorName() != null && req.getHexCode() != null) {
            Color color = colorRepo
                    .findByNameAndHexCode(req.getColorName(), req.getHexCode())
                    .orElseGet(() -> {
                        Color c = new Color();
                        c.setName(req.getColorName());
                        c.setHexCode(req.getHexCode());
                        return colorRepo.save(c);
                    });
            variant.setColor(color);
        }


        if (req.getPrice() != null) {
            variant.setPrice(req.getPrice());
        }

        if (req.getStock() != null) {
            variant.setStock(req.getStock());
        }

        variantRepo.save(variant);
    }


    public void delete(Long variantId) {
        variantRepo.deleteById(variantId);
    }

    public List<ProductVariants> getByProduct(String productCode) {

        Product product = productRepo.findByProductCode(productCode)
                .orElseThrow(() -> new RuntimeException("Product not found !!! XD"));

        return variantRepo.findByProduct(product);
    }
}
