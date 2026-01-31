package com.example.BKENDelitesport.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class ReqMNGproduct {
        private String product_code;
        private String name;
        private String description;
        private String status;
        private Long categoryId;
        private Long brandId;
        private LocalDate releaseDate;
        private String color;
}
