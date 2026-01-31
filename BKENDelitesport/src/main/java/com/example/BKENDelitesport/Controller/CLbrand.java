package com.example.BKENDelitesport.Controller;

import com.example.BKENDelitesport.Model.Brand;
import com.example.BKENDelitesport.Repo.RPbrand;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
@RequiredArgsConstructor
public class CLbrand {

    private final RPbrand brandRepository;

    @GetMapping
    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }
}
