package com.example.BKENDelitesport.Repo;

import com.example.BKENDelitesport.Model.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RPbrand extends JpaRepository<Brand, Long> {
}
