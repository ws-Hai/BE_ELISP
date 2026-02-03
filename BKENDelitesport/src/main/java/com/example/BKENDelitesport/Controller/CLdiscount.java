package com.example.BKENDelitesport.Controller;

import com.example.BKENDelitesport.Model.Discount;
import com.example.BKENDelitesport.Repo.RPdiscount;
import com.example.BKENDelitesport.Service.SVproduct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/discounts")
@RequiredArgsConstructor
public class CLdiscount {

    @Autowired
    private RPdiscount repodc;

    @GetMapping("/active")
    public List<Discount> getActiveDiscounts() {
        return repodc.findActiveDiscounts();
    }


}
