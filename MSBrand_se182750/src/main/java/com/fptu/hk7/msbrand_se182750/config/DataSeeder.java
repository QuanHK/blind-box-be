package com.fptu.hk7.msbrand_se182750.config;

import com.fptu.hk7.msbrand_se182750.entity.BlindBox;
import com.fptu.hk7.msbrand_se182750.entity.Brand;
import com.fptu.hk7.msbrand_se182750.repository.BlindBoxRepository;
import com.fptu.hk7.msbrand_se182750.repository.BrandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final BrandRepository brandRepo;
    private final BlindBoxRepository boxRepo;

    @Override
    public void run(String... args) {
        var popmart = new Brand(null, "POP MART", "China");
        var funko = new Brand(null, "Funko", "USA");
        var kidrobot = new Brand(null, "Kidrobot", "USA");
        brandRepo.saveAll(List.of(popmart, funko, kidrobot));

        boxRepo.saveAll(List.of(
                new BlindBox(null, "Mystic Creatures Series 1", popmart, "Rare", new BigDecimal("29.99"), LocalDate.of(2024,1,15),150),
                new BlindBox(null, "Cyberpunk Warriors", funko, "Ultra Rare", new BigDecimal("49.99"), LocalDate.of(2023,11,20),75),
                new BlindBox(null, "Fantasy Legends", popmart, "Common", new BigDecimal("19.99"), LocalDate.of(2024,2,10),200),
                new BlindBox(null, "Space Explorers", kidrobot, "Epic", new BigDecimal("59.99"), LocalDate.of(2023,12,5),50),
                new BlindBox(null, "Neon Anime Stars", popmart, "Legendary", new BigDecimal("99.99"), LocalDate.of(2024,3,1),25)
        ));
    }
}
