package com.example.BKENDelitesport.Repo;

import com.example.BKENDelitesport.Model.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RPsize extends JpaRepository<Size, Long> {}
