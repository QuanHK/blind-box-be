package com.fptu.hk7.msbrand_se182750.repository;

import com.fptu.hk7.msbrand_se182750.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Integer> {
    Optional<Brand> getBrandByBrandId(Integer brandId);
}
