package com.ty.spring;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity; // Needed for @PreAuthorize
import org.springframework.security.crypto.password.PasswordEncoder;

@EnableMethodSecurity // CRITICAL: Enables method-level security
@SpringBootApplication
public class MovieLibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(MovieLibraryApplication.class, args);
    }

    @Bean
    public CommandLineRunner createAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Your current Admin user is: admin / admin123
            if (userRepository.findByUsername("admin").isEmpty()) {
                
                String adminUsername = "admin";
                String rawPassword = "admin123"; 
                String encodedPassword = passwordEncoder.encode(rawPassword);
                
                // FIX: Use setters for proper initialization
                User admin = new User(); 
                admin.setUsername(adminUsername);
                admin.setPassword(encodedPassword);
                admin.setRole("ROLE_ADMIN"); 
                admin.setEnabled(true); // Now works after fixing User.java
                
                userRepository.save(admin);
                
                System.out.println("-------------------------------------------------");
                System.out.println("ADMIN USER CREATED FOR MOVIE LIBRARY PROJECT");
                System.out.println("Username: admin");
                System.out.println("Password: admin123");
                System.out.println("-------------------------------------------------");
            }
        };
    }
}