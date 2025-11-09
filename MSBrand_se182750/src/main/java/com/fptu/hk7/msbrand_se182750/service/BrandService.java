package com.fptu.hk7.msbrand_se182750.service;

import com.fptu.hk7.msbrand_se182750.entity.Brand;
import com.fptu.hk7.msbrand_se182750.entity.BrandDto;

import java.util.List;

public interface BrandService {
    List<BrandDto> getAll();
    Brand getEntityById(int id);
}
