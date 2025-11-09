package com.fptu.hk7.msblindbox_se182750.controller;

import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxDto;
import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxRequest;
import com.fptu.hk7.msblindbox_se182750.service.BlindBoxService;
import com.fptu.hk7.msblindbox_se182750.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blind-box")
@RequiredArgsConstructor
public class BlindBoxController {
    private final BlindBoxService blindBoxService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<BlindBoxDto>>> getAll(){
        return ResponseEntity.ok(
                ApiResponse.<List<BlindBoxDto>>builder()
                        .data(blindBoxService.getAll())
                        .build()
        );
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PostMapping
    public ResponseEntity<ApiResponse<BlindBoxDto>> create(@Valid @RequestBody BlindBoxRequest request) throws BadRequestException {
        return ResponseEntity.ok(
                ApiResponse.<BlindBoxDto>builder()
                        .data(blindBoxService.create(request))
                        .build()
        );
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @PutMapping("/{blindBoxId}")
    public ResponseEntity<ApiResponse<BlindBoxDto>> update(@RequestBody BlindBoxRequest request,
                                                           @PathVariable Integer blindBoxId) throws BadRequestException {
        return ResponseEntity.ok(
                ApiResponse.<BlindBoxDto>builder()
                        .message("update successfully")
                        .data(blindBoxService.update(blindBoxId, request))
                        .build()
        );
    }

    @PreAuthorize("hasRole('ADMINISTRATOR')")
    @DeleteMapping("/{blindBoxId}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer blindBoxId) throws BadRequestException {
        blindBoxService.delete(blindBoxId);
        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .message("delete successfully")
                        .build()
        );
    }
}
