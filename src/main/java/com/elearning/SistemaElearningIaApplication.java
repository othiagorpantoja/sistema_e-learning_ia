package com.elearning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Sistema de E-learning com IA
 * Demonstração das capacidades do Cursor AI para geração automática de código
 */
@SpringBootApplication
@EnableAsync
@EnableScheduling
public class SistemaElearningIaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SistemaElearningIaApplication.class, args);
    }
}
