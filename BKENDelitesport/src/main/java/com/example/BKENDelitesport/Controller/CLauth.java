package com.example.BKENDelitesport.Controller;

import com.example.BKENDelitesport.Model.Account;
import com.example.BKENDelitesport.Model.Roles;
import com.example.BKENDelitesport.Repo.RPaccount;
import com.example.BKENDelitesport.Repo.RProle;
import com.example.BKENDelitesport.Service.SVauth;
import com.example.BKENDelitesport.dto.Reqlogin;
import com.example.BKENDelitesport.dto.Reqregister;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/api/auth")
@CrossOrigin
public class CLauth {

    private final SVauth sv;
@Autowired
RPaccount rpaccount;
@Autowired
RProle rprole;
    public CLauth(SVauth sv) {
        this.sv = sv;
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication auth) {

        if (auth == null) {
            return ResponseEntity.status(401).body("Not logged in");
        }

        String gmail;
        String username;

        if (auth.getPrincipal() instanceof org.springframework.security.oauth2.core.user.OAuth2User oauth) {
            gmail = oauth.getAttribute("email");
            username = oauth.getAttribute("name"); // real display name
        } else {
            gmail = auth.getName();
            username = gmail.split("@")[0];
        }

        Account acc = rpaccount.findByGmail(gmail)
                .orElseGet(() -> {
                    Account newacc = new Account();
                    newacc.setGmail(gmail);
                    newacc.setUsername(username);
newacc.setPassword("");
                    Roles userRole = rprole.findByName("USER")
                            .orElseThrow(() -> new RuntimeException("ROLE USER missing"));

                    newacc.getRoles().add(userRole);
                    return rpaccount.save(newacc);
                });

        return ResponseEntity.ok(
                Map.of(
                        "username", acc.getUsername(),
                        "roles", acc.getRoles().stream().map(Roles::getName).toList()
                )
        );
    }



    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Reqregister req){
        sv.register(req);
        return ResponseEntity.ok("Register success");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Reqlogin req) {
        var acc = sv.login(req);

        return ResponseEntity.ok(
                Map.of(
                        "id", acc.getId(),
                        "accountCode", acc.getAccountCode(),
                        "role", acc.getRoles(),
                        "username", acc.getUsername()
                )
        );
    }
}
