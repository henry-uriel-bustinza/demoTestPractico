package com.example.demoTestPractico.service;

import com.example.demoTestPractico.models.Cuenta;

import java.math.BigDecimal;
import java.util.Optional;

public interface CuentaService {
    Optional<Cuenta> findById(Long id);
    //int revisarTransferencia(Long id);
    BigDecimal revisarTransferencia(Long id);
    BigDecimal revisarSaldo(Long id);

    void transferencia(Long numeroCuentaOrigen,
                       Long numeroCuentaDestino,
                       BigDecimal monto,
                       Long bancoId);


}
