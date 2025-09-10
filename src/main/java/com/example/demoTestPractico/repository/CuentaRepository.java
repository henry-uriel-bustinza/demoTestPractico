package com.example.demoTestPractico.repository;

import com.example.demoTestPractico.models.Cuenta;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
public interface CuentaRepository {
    List<Cuenta> findAll();
    Optional<Cuenta> findById(Long id);
    void update(Cuenta cuenta);
}
