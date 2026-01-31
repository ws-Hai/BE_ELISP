package com.example.BKENDelitesport.Controller;
import com.example.BKENDelitesport.Repo.RPcategory;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.example.BKENDelitesport.Model.Category;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CLcategories {

        private final RPcategory categoryRepository;
        @GetMapping
        public List<Category> getAllCategories() {
            return categoryRepository.findAll();

    }

}
