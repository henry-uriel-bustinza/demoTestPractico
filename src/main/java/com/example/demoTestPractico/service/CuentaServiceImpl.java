package com.example.demoTestPractico.service;

import com.example.demoTestPractico.models.Banco;
import com.example.demoTestPractico.models.Cuenta;
import com.example.demoTestPractico.repository.BancoRepository;
import com.example.demoTestPractico.repository.CuentaRepository;
import jakarta.persistence.Id;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class CuentaServiceImpl implements CuentaService{
    private final CuentaRepository cuentaRepository;
    private final BancoRepository bancoRepository;

    public CuentaServiceImpl(CuentaRepository cuentaRepository, BancoRepository bancoRepository) {
        this.cuentaRepository = cuentaRepository;
        this.bancoRepository = bancoRepository;
    }

    @Override
    public Optional<Cuenta> findById(Long id) {
        return this.cuentaRepository.findById(id);
    }

    @Override
    public BigDecimal revisarTransferencia(Long id) {
        Banco banco = this.bancoRepository.findById(id);
        return banco.getTotalTransferencia();
    }

    @Override
    public BigDecimal revisarSaldo(Long id) {
        Cuenta cuenta = this.cuentaRepository.findById(id).get();
        //return null;
        return cuenta.getSaldo();
    }

    @Override
    public void transferencia(Long numeroCuentaOrigen, Long numeroCuentaDestino, BigDecimal monto, Long bancoId) {
        Cuenta cuentaOrigen = this.cuentaRepository.findById(numeroCuentaOrigen).get();
        cuentaOrigen.setSaldo(monto);

        Cuenta cuentaDestino = this.cuentaRepository.findById(numeroCuentaDestino).get();
        cuentaDestino.setSaldo(monto);

        Banco banco = this.bancoRepository.findById(bancoId);
        BigDecimal totalTransferencia = banco.getTotalTransferencia();

        totalTransferencia.add(BigDecimal.ONE);
        banco.setTotalTransferencia(totalTransferencia);
        bancoRepository.update(banco);
    }
}
