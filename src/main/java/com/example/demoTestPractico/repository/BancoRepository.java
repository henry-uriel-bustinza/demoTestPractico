package com.example.demoTestPractico.repository;

import com.example.demoTestPractico.models.Banco;
import org.springframework.stereotype.Repository;

import java.util.List;
public interface BancoRepository {
    List<Banco> findAll();
    Banco findById(Long Id);
    void update(Banco banco);
}
