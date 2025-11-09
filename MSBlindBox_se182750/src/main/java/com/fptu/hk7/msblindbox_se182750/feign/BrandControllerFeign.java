package com.fptu.hk7.msblindbox_se182750.feign;

import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxDto;
import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxRequest;
import com.fptu.hk7.msblindbox_se182750.shared.dto.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "brand-service", url = "${brand-service.url}")
public interface BrandControllerFeign {
    @PostMapping("/brand/blind-box")
    ResponseEntity<ApiResponse<BlindBoxDto>> create(@RequestBody BlindBoxRequest request);

    @PutMapping("/brand/blind-box/{blindBoxId}")
    ResponseEntity<ApiResponse<BlindBoxDto>> update(@RequestBody BlindBoxRequest request,
                                                    @PathVariable Integer blindBoxId);

    @DeleteMapping("/brand/blind-box/{blindBoxId}")
    ResponseEntity<ApiResponse<Void>> delete(@PathVariable Integer blindBoxId);

    @GetMapping("/brand/blind-box")
    ResponseEntity<ApiResponse<List<BlindBoxDto>>> getAll();
}
