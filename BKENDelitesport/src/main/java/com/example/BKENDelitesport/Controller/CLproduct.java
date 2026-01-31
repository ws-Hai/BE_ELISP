package com.example.BKENDelitesport.Controller;

import com.example.BKENDelitesport.Model.Brand;
import com.example.BKENDelitesport.Model.Category;
import com.example.BKENDelitesport.Model.Product;
import com.example.BKENDelitesport.Repo.RPbrand;
import com.example.BKENDelitesport.Repo.RPcategory;
import com.example.BKENDelitesport.Repo.RPproduct;
import com.example.BKENDelitesport.Service.SVproduct;
import com.example.BKENDelitesport.dto.ReqProductEdit;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/products")
@RequiredArgsConstructor
public class CLproduct {

    private final SVproduct productService;

    @PostMapping
    public Product create(@RequestBody ReqProductEdit req) {
        return productService.createFromEdit(req);
    }

@Autowired
private RPproduct productRepository;
    @Autowired
    private RPbrand brandRepository;
    @Autowired
    private RPcategory categoryRepository;
@PutMapping("/{id}")
public Product updateProduct(
        @PathVariable Long id,
        @RequestBody ReqProductEdit req
) {
    Product product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));

    // BASIC FIELDS
    product.setName(req.getName());
    product.setDescription(req.getDescription());
    product.setStatus(req.getStatus());

    // BRAND (REQUIRED)
    Brand brand = brandRepository.findById(req.getBrandId())
            .orElseThrow(() -> new RuntimeException("Brand not found"));
    product.setBrand(brand);

    // CATEGORY (REQUIRED)
    Category category = categoryRepository.findById(req.getCategoryId())
            .orElseThrow(() -> new RuntimeException("Category not found"));
    product.setCategory(category);

    return productRepository.save(product);
}


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }


    @PutMapping("/{productId}/discount/{discountId}")
    public void attachDiscount(
            @PathVariable Long productId,
            @PathVariable Long discountId
    ) {
        productService.attachDiscount(productId, discountId);
    }

    @DeleteMapping("/{productId}/discount")
    public void removeDiscount(@PathVariable Long productId) {
        productService.removeDiscount(productId);
    }
}

