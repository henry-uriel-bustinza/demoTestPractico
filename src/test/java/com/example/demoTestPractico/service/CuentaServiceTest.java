package com.example.demoTestPractico.service;

import com.example.demoTestPractico.models.Cuenta;
import com.example.demoTestPractico.repository.BancoRepository;
import com.example.demoTestPractico.repository.CuentaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;
import static org.mockito.Mockito.*;


public class CuentaServiceTest {
    @Test
    void testRevisarSaldo() {
        CuentaRepository cuentaRepository = mock(CuentaRepository.class);

        BancoRepository bancoRepository = mock(BancoRepository.class);

        when(cuentaRepository.findById(20l)).thenReturn(Optional.of(new Cuenta(20l,"carmen", new BigDecimal(100))));

        //representaciond e implmenetacion de objeto, de la capa de logicaSERVICE

        CuentaServiceImpl service = new CuentaServiceImpl(cuentaRepository, bancoRepository);
        ////enlace echo y ya podemos verificar
        //dado un caso
        BigDecimal saldo = service.revisarSaldo(20l);
        //confirmo representacion
        Assertions.assertEquals("15", saldo.toString());

        verify(cuentaRepository).findById(20l);
    }
}
