package com.example.demo.controller;

import com.example.demo.model.TM_USER;
import com.example.demo.repository.TMUserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final TMUserRepository userRepository;

    public UserController(TMUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<TM_USER> getAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<TM_USER> createUser(@RequestBody TM_USER user) {
        return ResponseEntity.ok(userRepository.save(user));
    }
}
