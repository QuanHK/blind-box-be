package com.fptu.hk7.msblindbox_se182750.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BrandDto {
    Integer brandId;
    String brandName;
    String countryOfOrigin;
}