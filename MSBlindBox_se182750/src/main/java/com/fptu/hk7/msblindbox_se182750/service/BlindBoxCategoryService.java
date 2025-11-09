package com.fptu.hk7.msblindbox_se182750.service;

import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxCategoryDto;
import com.fptu.hk7.msblindbox_se182750.entity.BlindBoxCategory;

import java.util.List;

public interface BlindBoxCategoryService {
    BlindBoxCategory getEntityById(int id);

    List<BlindBoxCategoryDto> getAll();
}
