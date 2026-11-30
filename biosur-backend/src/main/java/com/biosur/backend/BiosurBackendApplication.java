package com.biosur.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"com.biosur.backend", "cl.biosur.backend"})
@EntityScan(basePackages = {"cl.biosur.backend.model", "com.biosur.backend.model"})
@EnableJpaRepositories(basePackages = {"cl.biosur.backend.repository", "com.biosur.backend.repository"})
public class BiosurBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BiosurBackendApplication.class, args);
    }
}
