package com.fptu.hk7.msblindbox_se182750.service;

import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxCategoryDto;
import com.fptu.hk7.msblindbox_se182750.entity.BlindBoxCategory;
import com.fptu.hk7.msblindbox_se182750.repository.BlindBoxCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BlindBoxCategoryServiceImpl implements BlindBoxCategoryService{
    private final BlindBoxCategoryRepository blindBoxCategoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public BlindBoxCategory getEntityById(int id) {
        return blindBoxCategoryRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Category not found"));
    }

    @Override
    public List<BlindBoxCategoryDto> getAll() {
            return blindBoxCategoryRepository.findAll().stream().map((element) -> modelMapper.map(element, BlindBoxCategoryDto.class)).collect(Collectors.toList());
    }

}
