package com.example.BKENDelitesport.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@AllArgsConstructor
@Getter
@Setter
public class Reqaccount {

    private String username;
    private Set<String> roles;
}
