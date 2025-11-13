package com.directclothing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication(scanBasePackages = {"com.directclothing.controller", "com.directclothing.config"})
public class DirectClothingApplication {
    public static void main(String[] args) {
        SpringApplication.run(DirectClothingApplication.class, args);
    }
}