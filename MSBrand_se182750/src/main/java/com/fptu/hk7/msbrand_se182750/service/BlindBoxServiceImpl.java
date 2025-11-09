package com.fptu.hk7.msbrand_se182750.service;

import com.fptu.hk7.msbrand_se182750.dto.BlindBoxRequest;
import com.fptu.hk7.msbrand_se182750.entity.BlindBox;
import com.fptu.hk7.msbrand_se182750.entity.BlindBoxDto;
import com.fptu.hk7.msbrand_se182750.entity.Brand;
import com.fptu.hk7.msbrand_se182750.entity.BrandDto;
import com.fptu.hk7.msbrand_se182750.repository.BlindBoxRepository;
import com.fptu.hk7.msbrand_se182750.shared.exception.ConflictException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlindBoxServiceImpl implements BlindBoxService{
    private final BrandService brandService;
    private final BlindBoxRepository blindBoxRepository;
    private final ModelMapper modelMapper;

    private BlindBox toEntity(BlindBoxRequest request, BlindBox blindBox){
        Brand brand = brandService.getEntityById(request.getBrandId());

        blindBox.setName(request.getName());
        blindBox.setBrand(brand);
        blindBox.setRarity(request.getRarity());
        blindBox.setPrice(request.getPrice());
        blindBox.setStock(request.getStock());
        blindBox.setReleaseDate(request.getReleaseDate());

        return blindBox;
    }

    private BlindBoxDto toDto(BlindBox blindBox){

        return BlindBoxDto.builder()
                .blindBoxId(blindBox.getBlindBoxId())
                .name(blindBox.getName())
                .stock(blindBox.getStock())
                .rarity(blindBox.getRarity())
                .price(blindBox.getPrice())
                .releaseDate(blindBox.getReleaseDate())
                .brand(modelMapper.map(blindBox.getBrand(), BrandDto.class))
                .build();
    }

    @Override
    public BlindBoxDto create(BlindBoxRequest request) {
        BlindBox blindBox = new BlindBox();
        BlindBox savedBlindBox = blindBoxRepository.save(toEntity(request, blindBox));

        return toDto(savedBlindBox);
    }

    @Override
    public BlindBoxDto update(Integer blindBoxId, BlindBoxRequest request) {
        BlindBox blindBox = blindBoxRepository.findById(blindBoxId)
                .orElseThrow(()-> new ConflictException("Blind box not found"));

        BlindBox savedBlindBox = blindBoxRepository.save(toEntity(request, blindBox));

        return toDto(savedBlindBox);
    }

    @Transactional
    @Override
    public void delete(Integer blindBoxId) throws BadRequestException {
        try {
            blindBoxRepository.deleteBlindBoxByBlindBoxId(blindBoxId);
        } catch (Exception e) {
            throw new BadRequestException("Blind box not found");
        }

    }

    @Transactional
    @Override
    public List<BlindBoxDto> getAll() {
        try {
            List<BlindBox> blindBoxes = blindBoxRepository.getAllByOrderByReleaseDateDesc();

            return blindBoxes.stream().map(this::toDto).toList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
