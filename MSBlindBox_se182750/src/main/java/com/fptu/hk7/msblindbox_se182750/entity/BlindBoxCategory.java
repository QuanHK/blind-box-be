package com.fptu.hk7.msblindbox_se182750.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "BlindBoxCategories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BlindBoxCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryId;

    @Column(nullable = false, length = 255)
    private String categoryName;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String rarityLevel;
    private String priceRange;
}

