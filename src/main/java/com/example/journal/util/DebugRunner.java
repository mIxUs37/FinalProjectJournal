package com.example.journal.util;

import com.example.journal.repository.RoleRepository;
import com.example.journal.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DebugRunner implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;

    public DebugRunner(RoleRepository roleRepository, UserRepository userRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        System.out.println("ROLE STUDENT exists? " + roleRepository.findByName("STUDENT").isPresent());
        System.out.println("Users count: " + userRepository.count());
    }
}
