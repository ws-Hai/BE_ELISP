package com.example.BKENDelitesport.Repo;

import com.example.BKENDelitesport.Model.Color;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RPcolor extends JpaRepository<Color, Long> {
    Optional<Color> findByNameAndHexCode(String name, String hexCode);

}
