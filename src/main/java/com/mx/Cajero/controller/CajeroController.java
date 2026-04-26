package com.mx.Cajero.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.Cajero.dto.CajeroDto;
import com.mx.Cajero.service.CajeroService;

@RestController
@RequestMapping("/api/cajero")
@CrossOrigin 
public class CajeroController {

    @Autowired
    private CajeroService service;

    @PostMapping("/retirar")
    public ResponseEntity<CajeroDto> retirar(@RequestParam Double monto) {
        return ResponseEntity.ok(service.procesarRetiro(monto));
    }

    @PostMapping("/recargar")
    public ResponseEntity<String> recargar() {
        service.recargarCajero();
        return ResponseEntity.ok("Cajero recargado a $12,550.00 MXN");
    }
}