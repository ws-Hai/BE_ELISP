package com.example.BKENDelitesport.Service;

import com.example.BKENDelitesport.Model.Account;
import com.example.BKENDelitesport.Repo.RPaccount;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class SVuser implements UserDetailsService {

    private final RPaccount rpacc;

    public SVuser(RPaccount repository) {
        this.rpacc = repository;
    }


    public UserDetails loadUserByUsername(String gmail){
    Account acc = rpacc.findByGmail(gmail).orElseThrow(
            () -> new UsernameNotFoundException("Not Found !!! XD"));

    return User.builder()
            .username(acc.getGmail())
            .password(acc.getPassword())
            .authorities(
                    acc.getRoles().stream()
                            .map(r -> "ROLE_" + r.getName())
                            .toArray(String[]::new)

            ).build();
}
}
