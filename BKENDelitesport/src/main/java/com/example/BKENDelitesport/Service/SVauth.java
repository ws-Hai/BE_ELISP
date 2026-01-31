package com.example.BKENDelitesport.Service;

import com.example.BKENDelitesport.Model.Account;
import com.example.BKENDelitesport.Model.Roles;
import com.example.BKENDelitesport.Repo.RPaccount;
import com.example.BKENDelitesport.Repo.RProle;
import com.example.BKENDelitesport.dto.Reqlogin;
import com.example.BKENDelitesport.dto.Reqregister;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SVauth {

    @Autowired
    private RPaccount repo;
@Autowired
private RProle rprole;

    private final PasswordEncoder passwordEncoder;

    public SVauth(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public void register(Reqregister reqregister) {

        System.out.println("ROLE RECEIVED = [" + reqregister.role + "]");
        System.out.println("Pass RECEIVED = [" + reqregister.password + "]");
        String encodedPassword = passwordEncoder.encode(reqregister.password);
        System.out.println("ENCODED PASSWORD = [" + encodedPassword + "]");


        if(repo.existsByGmail((reqregister.gmail))){
        throw new RuntimeException("Email already exist !!!");
    }

    var acc = new Account();
    acc.setUsername(reqregister.username);
    acc.setGmail(reqregister.gmail);
    acc.setPhone(reqregister.phone);
        acc.setPassword(encodedPassword);
    Roles role = rprole.findByName(reqregister.role).orElseThrow(() -> new RuntimeException("Can't find Roles !!!"));

    acc.getRoles().add(role);

    repo.save(acc);
}

    public Account login(Reqlogin req) {

        System.out.println("RAW PASSWORD = [" + req.getPassword() + "]");


        Account acc = repo.findByGmail(req.getGmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));


        System.out.println("STORED HASH = [" + acc.getPassword() + "]");
        System.out.println("RAW TO CHECK = [" + req.getPassword() + "]");

        if (!passwordEncoder.matches(req.getPassword(), acc.getPassword())) {
            System.out.println("PASSWORD MISMATCH!");
            throw new RuntimeException("Invalid email or password");
        }

        System.out.println("LOGIN SUCCESSFUL!");
        System.out.println("ENC PASSWORD = [" + acc.getPassword() + "]");

        return acc;
    }

}
