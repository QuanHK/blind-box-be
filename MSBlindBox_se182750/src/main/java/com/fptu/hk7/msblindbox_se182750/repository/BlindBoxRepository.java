package com.fptu.hk7.msblindbox_se182750.repository;

import com.fptu.hk7.msblindbox_se182750.entity.BlindBox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlindBoxRepository extends JpaRepository<BlindBox, Integer> {
    void deleteBlindBoxByBlindBoxId(Integer blindBoxId);

    List<BlindBox> getAllByOrderByReleaseDateDesc();
}
