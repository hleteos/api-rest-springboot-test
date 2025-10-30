package com.example.demo.service;

import com.example.demo.model.TM_ROLE;
import com.example.demo.model.TM_USER;
import com.example.demo.repository.TMRoleRepository;
import com.example.demo.repository.TMUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class DataInit implements CommandLineRunner {

    private final TMRoleRepository roleRepository;
    private final TMUserRepository userRepository;

    public DataInit(TMRoleRepository roleRepository, TMUserRepository userRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
}
    @Override
    public void run(String... args) {
        if (roleRepository.count() == 0) {
            TM_ROLE adminRole = new TM_ROLE("admin");
            roleRepository.save(adminRole);

            TM_USER adminUser = new TM_USER("admin", "1234", adminRole);
            userRepository.save(adminUser);
        }
    }
}