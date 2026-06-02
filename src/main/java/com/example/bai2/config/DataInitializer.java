package com.example.bai2.config;

import com.example.bai2.entity.AppUser;
import com.example.bai2.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("root")) {
                AppUser user = new AppUser("root", passwordEncoder.encode("123456"), "STAFF");
                userRepository.save(user);
            }
        };
    }
}

