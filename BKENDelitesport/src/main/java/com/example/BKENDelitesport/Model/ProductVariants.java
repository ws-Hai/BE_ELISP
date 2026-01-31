package com.example.BKENDelitesport.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(
        name = "ProductVariants",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"product_id", "size_id", "color_id"})
        }
)
public class ProductVariants {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id")
    @JsonBackReference
    private Product product;

    @ManyToOne(optional = false)
    @JoinColumn(name = "size_id")
    @JsonBackReference
    private Size size;

    @ManyToOne(optional = false)
    @JoinColumn(name = "color_id")
    @JsonBackReference
    private Color color;

    private Double price;

    private Integer stock;
}
