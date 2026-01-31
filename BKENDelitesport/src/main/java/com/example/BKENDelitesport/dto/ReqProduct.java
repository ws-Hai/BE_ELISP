package com.example.BKENDelitesport.dto;

import com.example.BKENDelitesport.Enums.ENdiscount;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class ReqProduct {

    private Long id;
    private String name;
    private String description;
    private String brand;
    private String category;

    private Double originalPrice;

    private Long discountId;
    private ENdiscount discountType;
    private Double discountValue;

    private String imageUrl;

}
