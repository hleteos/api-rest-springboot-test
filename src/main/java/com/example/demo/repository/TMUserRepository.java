package com.example.demo.repository;

import com.example.demo.model.TM_USER;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TMUserRepository extends JpaRepository<TM_USER, Long> {

    Optional<TM_USER> findByUsername(String username);  // Método para buscar por username
}
