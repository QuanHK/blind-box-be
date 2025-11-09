package com.fptu.hk7.msbrand_se182750.controller;

import com.fptu.hk7.msbrand_se182750.entity.BrandDto;
import com.fptu.hk7.msbrand_se182750.service.BrandService;
import com.fptu.hk7.msbrand_se182750.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/brand")
@RequiredArgsConstructor
public class BrandController {
    private final BrandService brandService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<BrandDto>>> getAll(){
        return ResponseEntity.ok(
            ApiResponse.<List<BrandDto>>builder()
                    .data(brandService.getAll())
                    .build()
        );
    }
}
