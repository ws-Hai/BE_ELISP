package com.example.BKENDelitesport.Repo;

import com.example.BKENDelitesport.Model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface RPaccount extends JpaRepository<Account, Integer> {

    boolean existsByGmail(String gmail);
Optional<Account> findByUsername(String username);
    Optional<Account> findByGmail(String gmail);
}
