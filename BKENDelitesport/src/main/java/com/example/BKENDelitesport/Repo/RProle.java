package com.example.BKENDelitesport.Repo;

import com.example.BKENDelitesport.Model.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RProle extends JpaRepository<Roles, Long> {
    Optional<Roles> findByName(String name);
}
