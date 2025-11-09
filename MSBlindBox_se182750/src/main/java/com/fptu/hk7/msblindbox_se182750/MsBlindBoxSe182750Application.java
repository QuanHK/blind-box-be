package com.fptu.hk7.msblindbox_se182750;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsBlindBoxSe182750Application {

    public static void main(String[] args) {
        SpringApplication.run(MsBlindBoxSe182750Application.class, args);
    }

}
