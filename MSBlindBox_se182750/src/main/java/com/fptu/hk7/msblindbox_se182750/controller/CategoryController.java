package com.fptu.hk7.msblindbox_se182750.controller;

import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxCategoryDto;
import com.fptu.hk7.msblindbox_se182750.service.BlindBoxCategoryService;
import com.fptu.hk7.msblindbox_se182750.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {
    private final BlindBoxCategoryService blindBoxCategoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<BlindBoxCategoryDto>>> getAll(){
        return ResponseEntity.ok(
                ApiResponse.<List<BlindBoxCategoryDto>>builder()
                        .data(blindBoxCategoryService.getAll())
                        .build()
        );
    }
}
