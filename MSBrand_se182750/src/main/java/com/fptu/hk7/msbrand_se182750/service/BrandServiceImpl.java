package com.fptu.hk7.msbrand_se182750.service;

import com.fptu.hk7.msbrand_se182750.entity.Brand;
import com.fptu.hk7.msbrand_se182750.entity.BrandDto;
import com.fptu.hk7.msbrand_se182750.repository.BrandRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService{
    private final BrandRepository brandRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<BrandDto> getAll() {
        return brandRepository.findAll()
                .stream()
                .map((element) -> modelMapper.map(element, BrandDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public Brand getEntityById(int id) {
        return brandRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Brand not found"));
    }
}
