package com.m15.clicknbuy.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.m15.clicknbuy.entity.User;
import com.m15.clicknbuy.repository.UserRepository;

@Component
public class AdminInitializer implements CommandLineRunner {

    @Value("${admin.account.email}")
    private String adminEmail;

    @Value("${admin.account.password}")
    private String adminPassword;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (!userRepository.existsByEmail(adminEmail)) {
            User admin = new User();
            admin.setName("System Admin");
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setMobile(1000000000L + (long)(Math.random() * 8999999999L)); // Random 10 digit mobile
            admin.setGender("Other");
            admin.setOtp(0);
            admin.setVerified(true);
            admin.setRole("ADMIN");
            
            userRepository.save(admin);
            System.out.println("Admin account created successfully. Email: " + adminEmail);
        } else {
            System.out.println("Admin account already exists. Email: " + adminEmail);
        }
    }
}
