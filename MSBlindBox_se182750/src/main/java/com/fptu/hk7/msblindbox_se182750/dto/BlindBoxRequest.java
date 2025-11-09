package com.fptu.hk7.msblindbox_se182750.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fptu.hk7.msblindbox_se182750.shared.validation.TodayValidation;
import jakarta.validation.constraints.*;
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
    @Size(min = 10, message = "Name must be at least 10 characters long")
    String name;
    @NotNull(message = "Rarity cannot be null")
    String rarity;
    @NotNull(message = "Price cannot be null")
    @DecimalMin(value = "0.01", message = "Price must be greater than or equal to 0.01")
    BigDecimal price;

    @NotNull(message = "Release date cannot be null")
    @TodayValidation
    LocalDate releaseDate;

    @Min(value = 1, message = "Stock must be greater than or equal to 1")
    @Max(value = 100, message = "Stock must be less than or equal to 100")
    Integer stock;
    @NotNull(message = "Category ID cannot be null")
    Integer categoryId;
    @NotNull(message = "Brand ID cannot be null")
    Integer brandId;
}
