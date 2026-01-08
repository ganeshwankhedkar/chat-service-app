package com.capgemini.chat_history_service.initializer;

import com.capgemini.chat_history_service.entity.UserAccount;
import com.capgemini.chat_history_service.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CredentialsInitializer {

    @Bean
    public CommandLineRunner createAdminUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if(userRepository.findByUsername("admin").isEmpty()) {
                UserAccount userInfo = new UserAccount();
                userInfo.setUsername("admin");
                userInfo.setPassword(passwordEncoder.encode("admin"));
                userInfo.setDisplayName("Admin account");

                userRepository.save(userInfo);
                System.out.println("User created successfully.");
            } else {
                System.out.println("User already exists.");
            }
        };
    }
}
