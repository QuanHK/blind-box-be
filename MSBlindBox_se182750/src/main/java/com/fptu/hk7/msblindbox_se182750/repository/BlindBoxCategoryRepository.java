package com.fptu.hk7.msblindbox_se182750.repository;

import com.fptu.hk7.msblindbox_se182750.entity.BlindBoxCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlindBoxCategoryRepository extends JpaRepository<BlindBoxCategory, Integer> {
}
