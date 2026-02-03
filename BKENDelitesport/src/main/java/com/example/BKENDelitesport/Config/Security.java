package com.example.BKENDelitesport.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class Security {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth.requestMatchers("/api/auth/**", "/api/products/**", "/api/brands", "/api/categories","/api/sizes", "/api/admin/discounts/**" ).permitAll()
                        .anyRequest().authenticated())

                .formLogin(form -> form
                        .loginProcessingUrl("/api/auth/login")
                        .usernameParameter("gmail")
                        .passwordParameter("password")
                        .successHandler((req, resp, auth) -> resp.setStatus(200))
                        .failureHandler((req, resp, auth) -> resp.sendError(401))
                )
                .oauth2Login(oauth -> oauth
                        .successHandler((req, res, auth) -> res.sendRedirect("http://localhost:5173"))
                )
                .logout(logout -> logout
                        .logoutUrl("/api/auth/logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .logoutSuccessHandler((req, res, auth) -> res.setStatus(200))
                )

                .sessionManagement(session -> session
                        .maximumSessions(1)
                );

        return http.build();
    }
}
