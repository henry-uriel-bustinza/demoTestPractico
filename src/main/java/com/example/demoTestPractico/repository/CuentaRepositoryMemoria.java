package com.example.demoTestPractico.repository;

import com.example.demoTestPractico.models.Cuenta;

import java.math.BigDecimal;
import java.util.*;

public class CuentaRepositoryMemoria implements CuentaRepository{
    private final Map<Long,Cuenta> cuentaMap = new HashMap<>();

    public CuentaRepositoryMemoria() {
        cuentaMap.put(1l,new Cuenta(1l, "ciceron", new BigDecimal(100)));
        cuentaMap.put(2l,new Cuenta(2l, "crato", new BigDecimal(500)));
    }

    @Override
    public List<Cuenta> findAll() {
        return new ArrayList<>(cuentaMap.values());
    }

    @Override
    public Optional<Cuenta> findById(Long id) {
        return Optional.ofNullable(cuentaMap.get(id));
    }

    @Override
    public void update(Cuenta cuenta) {
        cuentaMap.put(cuenta.getId(),cuenta);
    }
}
