package com.fptu.hk7.msbrand_se182750.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BlindBoxDto implements Serializable {
    Integer blindBoxId;
    String name;
    String rarity;
    BigDecimal price;
    LocalDate releaseDate;
    Integer stock;
    BrandDto brand;
}