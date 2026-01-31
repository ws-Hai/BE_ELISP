package com.example.BKENDelitesport.Service;

import com.example.BKENDelitesport.Model.Brand;
import com.example.BKENDelitesport.Model.Category;
import com.example.BKENDelitesport.Model.Discount;
import com.example.BKENDelitesport.Model.Product;
import com.example.BKENDelitesport.PCgenerator;
import com.example.BKENDelitesport.Repo.RPbrand;
import com.example.BKENDelitesport.Repo.RPcategory;
import com.example.BKENDelitesport.Repo.RPdiscount;
import com.example.BKENDelitesport.Repo.RPproduct;
import com.example.BKENDelitesport.dto.ReqMNGproduct;
import com.example.BKENDelitesport.dto.ReqProduct;
import com.example.BKENDelitesport.dto.ReqProductEdit;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SVproduct {

    private final RPproduct productRepository;
    private final RPcategory categoryRepository;
    private final RPbrand brandRepository;
    private final PCgenerator codeGenerator;


    public List<ReqProduct> getProduct(){
        return productRepository.findHomepageProducts();
    }
    private final PCgenerator pcGenerator;

    public Product createFromEdit(ReqProductEdit req) {
        Product product = new Product();

        product.setName(req.getName());
        product.setDescription(req.getDescription());
        product.setStatus(req.getStatus());
        product.setReleaseDate(req.getReleaseDate());
        product.setProductCode(pcGenerator.generate()); // ✅ GENERATED HERE

        Brand brand = brandRepository.findById(req.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found"));
        product.setBrand(brand);

        Category category = categoryRepository.findById(req.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        product.setCategory(category);

        return productRepository.save(product);
    }

    private final RPdiscount discountRepository;

    @Transactional
    public void attachDiscount(Long productId, Long discountId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Discount discount = discountRepository.findById(discountId)
                .orElseThrow(() -> new RuntimeException("Discount not found"));

        if (!discount.isActive()) {
            throw new RuntimeException("Discount is not active");
        }

        // business rule: only ONE discount per product
        product.getDiscounts().clear();

        product.getDiscounts().add(discount);

        productRepository.save(product);
    }


    @Transactional
    public void removeDiscount(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.getDiscounts().clear();

        productRepository.save(product);
    }


    public Product update(ReqProductEdit req) {

        Product product = productRepository.findByProductCode(req.getProductCode())
                .orElseThrow(() -> new RuntimeException("Product not found !!! XD"));

        product.setName(req.getName());
        product.setDescription(req.getDescription());
        product.setStatus(req.getStatus());

        if (req.getCategoryId() != null) {
            Category category = categoryRepository.findById(req.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found !!! XD"));
            product.setCategory(category);
        }

        if (req.getBrandId() != null) {
            Brand brand = brandRepository.findById(req.getBrandId())
                    .orElseThrow(() -> new RuntimeException("Brand not found !!!XD"));
            product.setBrand(brand);
        }

        return productRepository.save(product);
    }


    public void delete(Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.delete(p);
    }
}
