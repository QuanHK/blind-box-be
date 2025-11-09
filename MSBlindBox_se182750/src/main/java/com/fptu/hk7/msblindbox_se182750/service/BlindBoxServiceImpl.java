package com.fptu.hk7.msblindbox_se182750.service;

import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxCategoryDto;
import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxDto;
import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxRequest;
import com.fptu.hk7.msblindbox_se182750.entity.BlindBox;
import com.fptu.hk7.msblindbox_se182750.entity.BlindBoxCategory;
import com.fptu.hk7.msblindbox_se182750.feign.BrandControllerFeign;
import com.fptu.hk7.msblindbox_se182750.repository.BlindBoxRepository;
import com.fptu.hk7.msblindbox_se182750.shared.exception.ConflictException;
import feign.FeignException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class BlindBoxServiceImpl implements BlindBoxService {
    private final BlindBoxRepository blindBoxRepository;
    private final BlindBoxCategoryService blindBoxCategoryService;
    private final ModelMapper modelMapper;
    private final BrandControllerFeign brandControllerFeign;

    private BlindBox toEntity(BlindBoxRequest request, BlindBox blindBox) {

        BlindBoxCategory category = blindBoxCategoryService.getEntityById(request.getCategoryId());

        blindBox.setName(request.getName());
        blindBox.setCategory(category);
        blindBox.setRarity(request.getRarity());
        blindBox.setPrice(request.getPrice());
        blindBox.setStock(request.getStock());
        blindBox.setReleaseDate(request.getReleaseDate());

        return blindBox;
    }

    private BlindBoxDto mergeDto(BlindBox blind, BlindBoxDto brandDto) {
        brandDto.setCategory(modelMapper.map(blind.getCategory(), BlindBoxCategoryDto.class));
        return brandDto;
    }

    @Transactional
    @Override
    public BlindBoxDto create(BlindBoxRequest request) {
        try {
            BlindBox blindBox = new BlindBox();
            BlindBox savedBlindBox = blindBoxRepository.save(toEntity(request, blindBox));

            // sync data
            BlindBoxDto syncDto = Objects.requireNonNull(brandControllerFeign.create(request).getBody()).getData();
            return mergeDto(savedBlindBox, syncDto);
        } catch (FeignException e) {
            throw new RuntimeException(e);
        }
    }

    @Transactional
    @Override
    public BlindBoxDto update(Integer blindBoxId, BlindBoxRequest request) {
        BlindBox blindBox = blindBoxRepository.findById(blindBoxId)
                .orElseThrow(() -> new ConflictException("Blind box not found"));
        try {
            BlindBox savedBlindBox = blindBoxRepository.save(toEntity(request, blindBox));

            // sync data
            BlindBoxDto syncDto = Objects.requireNonNull(brandControllerFeign.update(request, blindBoxId).getBody()).getData();

            return mergeDto(savedBlindBox, syncDto);
        } catch (FeignException e) {
            throw new RuntimeException(e);
        }

    }

    @Transactional
    @Override
    public void delete(Integer blindBoxId) {
        try {
            blindBoxRepository.deleteBlindBoxByBlindBoxId(blindBoxId);

            // sync
            brandControllerFeign.delete(blindBoxId);
        } catch (FeignException e) {
            throw new RuntimeException(e);
        }
    }

    @Transactional
    @Override
    public List<BlindBoxDto> getAll() {
        try {
            List<BlindBox> blindBoxes = blindBoxRepository.getAllByOrderByReleaseDateDesc();

            // feign get data
            List<BlindBoxDto> brandBlindBoxes = Objects.requireNonNull(brandControllerFeign.getAll().getBody()).getData();

            List<BlindBoxDto> dtos = new java.util.ArrayList<>(brandBlindBoxes.stream().map(box -> {
                BlindBox blindBox = blindBoxes.stream().filter(entity -> Objects.equals(box.getBlindBoxId(), entity.getBlindBoxId())).findFirst().orElseThrow(() -> new ConflictException("Error when merge dto"));

                return mergeDto(blindBox, box);
            }).toList());
            dtos.sort((o1, o2) -> o2.getBlindBoxId().compareTo(o1.getBlindBoxId()));
            return dtos;
        } catch (FeignException e) {
            throw new RuntimeException(e);
        }
    }
}
