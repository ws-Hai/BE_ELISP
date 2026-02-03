package com.example.BKENDelitesport.Controller;

import com.example.BKENDelitesport.Model.Discount;
import com.example.BKENDelitesport.Service.SVdiscount;
import com.example.BKENDelitesport.dto.ReqMNGdiscount;
import com.example.BKENDelitesport.dto.ResMNGdiscount;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/discounts")
@RequiredArgsConstructor
public class CLMNGdiscount {

    private final SVdiscount sv;

    @GetMapping
    public List<ResMNGdiscount> getAll() {
        return sv.getAll();
    }   


    @PostMapping
    public Discount create(@RequestBody ReqMNGdiscount req) {
        return sv.create(req);
    }

    @PutMapping("/{id}")
    public Discount update(@PathVariable Long id, @RequestBody ReqMNGdiscount req) {
        return sv.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        sv.delete(id);
    }
}

