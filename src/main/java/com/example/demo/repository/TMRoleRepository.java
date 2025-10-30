package com.example.demo.repository;

import com.example.demo.model.TM_ROLE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TMRoleRepository extends JpaRepository<TM_ROLE, Long> {

    Optional<TM_ROLE> findByName(String name);  // Método para buscar por nombre de rol
}
