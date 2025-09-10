package com.example.demoTestPractico.repository;

import com.example.demoTestPractico.models.Banco;

import java.util.List;

public class BancoRepositoryMemoria implements BancoRepository{
    @Override
    public List<Banco> findAll() {
        return List.of();
    }

    @Override
    public Banco findById(Long Id) {
        return null;
    }

    @Override
    public void update(Banco banco) {

    }
}
