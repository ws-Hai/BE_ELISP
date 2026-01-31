package com.example.BKENDelitesport.Repo;

import com.example.BKENDelitesport.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RPcategory extends JpaRepository<Category, Long> {
}

