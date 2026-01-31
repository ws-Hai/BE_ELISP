package com.example.BKENDelitesport.Controller;

import com.example.BKENDelitesport.Service.SVProductVariant;
import com.example.BKENDelitesport.dto.ReqProductVariant;
import com.example.BKENDelitesport.dto.ReqUPproductVariant;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/products")
@RequiredArgsConstructor
public class CLproductVariant {

    private final SVProductVariant variantService;

    // GET variants by product
    @GetMapping("/{productId}/variants")
    public ResponseEntity<?> getVariants(@PathVariable Long productId) {
        return ResponseEntity.ok(variantService.getByProductId(productId));
    }

    // CREATE variant
    @PostMapping("/{productId}/variants")
    public ResponseEntity<?> createVariant(
            @PathVariable Long productId,
            @RequestBody ReqProductVariant req
    ) {
        variantService.createVariant(productId, req);
        return ResponseEntity.ok().build();
    }

    // UPDATE variant  ✅ THIS WAS MISSING
    @PutMapping("/variants/{variantId}")
    public ResponseEntity<?> updateVariant(
            @PathVariable Long variantId,
            @RequestBody ReqUPproductVariant req
    ) {
        variantService.updateVariant(variantId, req);
        return ResponseEntity.ok().build();
    }

    // DELETE variant ✅ THIS WAS MISSING
    @DeleteMapping("/variants/{variantId}")
    public ResponseEntity<?> deleteVariant(@PathVariable Long variantId) {
        variantService.delete(variantId);
        return ResponseEntity.ok().build();
    }
}
