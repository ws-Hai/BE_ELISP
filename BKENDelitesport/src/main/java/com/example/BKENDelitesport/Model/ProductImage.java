package com.example.BKENDelitesport.Model;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "ProductImages")
public class ProductImage {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne(optional = false, fetch = FetchType.LAZY)
        @JoinColumn(name = "product_id")
        private Product product;

        @Column(name = "image_url", nullable = false)
        private String imageUrl;

        @Column(name = "is_primary")
        private Boolean isPrimary;

        @Column(name = "sort_order")
        private Integer sortOrder;
}
