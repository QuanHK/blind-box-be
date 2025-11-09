package com.fptu.hk7.msblindbox_se182750.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BlindBoxDto implements Serializable {
    Integer blindBoxId;
    String name;
    String rarity;
    BigDecimal price;
    LocalDate releaseDate;
    Integer stock;

    BlindBoxCategoryDto category;

    BrandDto brand;
}