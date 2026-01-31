package com.example.BKENDelitesport.dto;

import lombok.Data;

@Data
public class ReqVariant {
    private String productCode;
    private Long sizeId;
    private Long colorId;
    private Double price;
    private Integer stock;
}
