package com.example.app;

import com.example.app.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    CommandLineRunner createDefaultUsers(UserService userService) {
        return args -> {
            userService.createUserIfNotExists("admin", "admin123", "ADMIN");
            userService.createUserIfNotExists("user", "user123", "USER");
        };
    }
}
