package com.swapthings;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.swapthings")
public class SwapThingsApplication {
    public static void main(String[] args) {
        SpringApplication.run(SwapThingsApplication.class, args);
    }
}