package com.example.BKENDelitesport.dto;

import lombok.Data;

@Data
public class ReqProductImage {
    private String productCode;
    private String imageUrl;
    private Boolean isPrimary;
    private Integer sortOrder;
}
