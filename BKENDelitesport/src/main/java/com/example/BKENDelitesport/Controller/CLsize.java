package com.example.BKENDelitesport.Controller;

import com.example.BKENDelitesport.Model.Size;
import com.example.BKENDelitesport.Repo.RPsize;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sizes")
@RequiredArgsConstructor
public class CLsize {

    private final RPsize sizeRepo;

    @GetMapping
    public List<Size> getAll() {
        return sizeRepo.findAll();
    }
}
