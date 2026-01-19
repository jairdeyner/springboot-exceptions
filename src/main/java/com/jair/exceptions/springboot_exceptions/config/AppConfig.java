package com.jair.exceptions.springboot_exceptions.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.jair.exceptions.springboot_exceptions.models.domain.User;

@Configuration
public class AppConfig {

    @Bean
    List<User> usersList() {
        return List.of(
                new User(1L, "Pepe", "Fresno"),
                new User(2L, "Juan", "Maradona"),
                new User(3L, "Pedro", "Peralta"));
    }
}
