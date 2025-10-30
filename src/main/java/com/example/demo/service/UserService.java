package com.example.demo.service;

import com.example.demo.model.TM_USER;
import com.example.demo.repository.TMUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private TMUserRepository userRepository;

    public TM_USER findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElse(null);  // Si no encuentra el usuario, retorna null (puedes manejar esto mejor con excepciones)
    }

    public TM_USER save(TM_USER user) {
        return userRepository.save(user);
    }
}
