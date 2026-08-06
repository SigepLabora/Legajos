package com.labora.group.sigep.advanced;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SigepAdvancedApplication {
    public static void main(String[] args) {
        SpringApplication.run(SigepAdvancedApplication.class, args);
    }
}