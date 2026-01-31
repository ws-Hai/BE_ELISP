package com.example.BKENDelitesport.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ReqProductEdit {
    private String productCode;
    private String name;
    private String description;
    private String status;
    private Long brandId;
    private Long categoryId;
    private LocalDate releaseDate;
}