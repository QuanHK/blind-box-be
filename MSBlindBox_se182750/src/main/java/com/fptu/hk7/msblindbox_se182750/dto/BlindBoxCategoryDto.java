package com.fptu.hk7.msblindbox_se182750.dto;

import com.fptu.hk7.msblindbox_se182750.entity.BlindBoxCategory;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BlindBoxCategoryDto{
    Integer categoryId;
    String categoryName;
    String description;
    String rarityLevel;
    String priceRange;
}