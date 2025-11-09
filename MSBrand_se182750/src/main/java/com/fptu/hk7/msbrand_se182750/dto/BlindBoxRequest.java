package com.fptu.hk7.msbrand_se182750.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fptu.hk7.msbrand_se182750.shared.validation.TodayValidation;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BlindBoxRequest {
    Integer blindBoxId;
    String name;
    String rarity;
    BigDecimal price;
    @TodayValidation
    LocalDate releaseDate;
    Integer stock;
    Integer brandId;
    Integer categoryId;
}
