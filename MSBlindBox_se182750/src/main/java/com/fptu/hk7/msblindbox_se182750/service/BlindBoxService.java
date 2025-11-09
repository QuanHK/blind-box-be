package com.fptu.hk7.msblindbox_se182750.service;

import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxDto;
import com.fptu.hk7.msblindbox_se182750.dto.BlindBoxRequest;
import org.apache.coyote.BadRequestException;

import java.util.List;

public interface BlindBoxService {
    BlindBoxDto create(BlindBoxRequest request) throws BadRequestException;
    BlindBoxDto update(Integer blindBoxId, BlindBoxRequest request) throws BadRequestException;

    void delete(Integer blindBoxId) throws BadRequestException;

    List<BlindBoxDto> getAll();
}
