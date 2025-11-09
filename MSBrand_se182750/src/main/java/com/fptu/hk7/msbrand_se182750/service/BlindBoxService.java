package com.fptu.hk7.msbrand_se182750.service;

import com.fptu.hk7.msbrand_se182750.dto.BlindBoxRequest;
import com.fptu.hk7.msbrand_se182750.entity.BlindBoxDto;
import org.apache.coyote.BadRequestException;

import java.util.List;

public interface BlindBoxService {
    BlindBoxDto create(BlindBoxRequest request);

    BlindBoxDto update(Integer blindBoxId, BlindBoxRequest request);

    void delete(Integer blindBoxId) throws BadRequestException;

    List<BlindBoxDto> getAll();
}
