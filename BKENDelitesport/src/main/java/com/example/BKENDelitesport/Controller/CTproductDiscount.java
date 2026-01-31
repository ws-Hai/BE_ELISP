package com.example.BKENDelitesport.Controller;

import com.example.BKENDelitesport.Service.SVproductDiscount;
import com.example.BKENDelitesport.dto.ReqRMdiscount;
import com.example.BKENDelitesport.dto.Reqdiscount;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/product-discount")
@RequiredArgsConstructor
public class CTproductDiscount {

    private final SVproductDiscount service;

    @PostMapping("/attach")
    public void attach(@RequestBody Reqdiscount req) {
        service.attachDiscount(req);
    }

    @PostMapping("/remove")
    public void remove(@RequestBody ReqRMdiscount req) {
        service.removeDiscount(req);
    }
}
