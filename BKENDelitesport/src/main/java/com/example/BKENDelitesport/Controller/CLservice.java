package com.example.BKENDelitesport.Controller;

import com.example.BKENDelitesport.Service.SVproduct;
import com.example.BKENDelitesport.dto.ReqProduct;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class CLservice {

    private final SVproduct sv;

    public CLservice(SVproduct sv) {
        this.sv = sv;
    }

    @GetMapping("/view")
public List<ReqProduct> productview() {
return sv.getProduct();
    }

}
