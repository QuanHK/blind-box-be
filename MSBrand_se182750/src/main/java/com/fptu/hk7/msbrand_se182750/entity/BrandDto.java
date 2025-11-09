package com.fptu.hk7.msbrand_se182750.entity;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BrandDto implements Serializable {
    Integer brandId;
    String brandName;
    String countryOfOrigin;
}