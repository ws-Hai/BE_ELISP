package com.example.BKENDelitesport.Model;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(
        name = "Colors",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"name", "hex_code"})
        }
)

public class Color {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;
    @Column(name = "hex_code")
    private String hexCode;
}
