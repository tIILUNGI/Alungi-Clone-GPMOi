package com.example.portal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.portal.user.User;
import com.example.portal.user.UserRole;
import com.example.portal.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@SpringBootApplication
@EnableScheduling
@EnableSpringDataWebSupport(pageSerializationMode = PageSerializationMode.VIA_DTO)
@EnableAsync
@RequiredArgsConstructor
public class PortalApplication {
    public static void main(String[] args) {
        SpringApplication.run(PortalApplication.class, args);
    }

    @Bean
    CommandLineRunner seed(UserRepository users, BCryptPasswordEncoder encoder) {
        return args -> {
            if (users.findByEmail("admin@gpmoi.org").isEmpty()) {
                users.save(User.builder()
                        .name("Admin")
                        .email("admin@gpmoi.org")
                        .password(encoder.encode("admin123"))
                        .role(UserRole.ADMIN)
                        .locale("en")
                        .timezone("UTC")
                        .emailVerified(true)
                        .locked(false)
                        .build());
            }
        };
    }
}
