package com.example.demoTestPractico.controller;

import com.example.demoTestPractico.models.Cuenta;
import com.example.demoTestPractico.service.CuentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/cuentas")
public class CuentaController {
    @Autowired
    private CuentaService cuentaService;

    @GetMapping("/{id}")
    public ResponseEntity<Cuenta> obtenerCuenta(@PathVariable Long id){
        Optional<Cuenta> cuenta = this.cuentaService.findById(id);
        //        .orElse(ResponseEntity.notFound().build());
        return cuenta.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
