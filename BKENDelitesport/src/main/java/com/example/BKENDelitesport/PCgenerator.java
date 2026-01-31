package com.example.BKENDelitesport;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PCgenerator {
    public String generate() {
        return "PRD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
