    package com.example.BKENDelitesport.dto;

    import lombok.Getter;
    import lombok.Setter;

    @Getter
    @Setter
    public class ReqUPproductVariant {
        private Long sizeId;
        private String colorName;
        private String hexCode;
        private Double price;
        private Integer stock;
        private Long discountId;

    }
