package com.example.BKENDelitesport.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ReqVproductVariant {

    private Long id;

    private Long sizeId;
    private Integer size;
    private String sizeName;

    private Long colorId;
    private String colorName;
    private String hexCode;

    private Double price;
    private Integer stock;
}
