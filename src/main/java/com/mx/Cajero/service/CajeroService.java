package com.mx.Cajero.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.Cajero.dao.ICajeroDao;
import com.mx.Cajero.dominio.Cajero;
import com.mx.Cajero.dto.CajeroDto;
import com.mx.Cajero.exception.SaldoInsuficienteException;

import java.util.*;

@Service
public class CajeroService {

    @Autowired
    private ICajeroDao dao;

    
    @Transactional
    public CajeroDto procesarRetiro(Double monto) {
    	if (monto > 12550) {
            throw new SaldoInsuficienteException("El monto solicitado excede el límite máximo del cajero ($12,550.00).");
        }
        List<Cajero> inventario = dao.findAll();
        // Ordenar de mayor a menor para entregar denominaciones grandes primero 
        inventario.sort(Comparator.comparing(Cajero::getValor).reversed());

        List<String> desgloseTexto = new ArrayList<>();
        Double restante = monto;

        for (Cajero c : inventario) {
            if (restante >= c.getValor() && c.getCantidad() > 0) {
                int cantidadNecesaria = (int) (restante / c.getValor());
                int cantidadEntregada = Math.min(cantidadNecesaria, c.getCantidad());

                if (cantidadEntregada > 0) {
                    // Formateamos el texto según el tipo 
                    String linea = c.getTipo() + " de " + c.getValor() + " : " + cantidadEntregada;
                    desgloseTexto.add(linea);
                    
                    restante -= (cantidadEntregada * c.getValor());
                    c.setCantidad(c.getCantidad() - cantidadEntregada);
                }
            }
        }

        if (restante > 0) {
            throw new SaldoInsuficienteException("El cajero no tiene suficiente efectivo o denominaciones para esta cantidad.");
        }

        dao.saveAll(inventario);
        return new CajeroDto(monto, desgloseTexto, "Retiro exitoso");
    }

    @Transactional
    public String recargarCajero() {
    
        List<Cajero> inventarioActual = dao.findAll();
        
        for (Cajero c : inventarioActual) {
            switch (c.getValor().toString()) {
                case "1000.0": c.setCantidad(2); break;
                case "500.0":  c.setCantidad(5); break;
                case "200.0":  c.setCantidad(10); break;
                case "100.0":  c.setCantidad(20); break;
                case "50.0":   c.setCantidad(30); break;
                case "20.0":   c.setCantidad(40); break;
                case "10.0":   c.setCantidad(50); break;
                case "5.0":    c.setCantidad(100); break;
                case "2.0":    c.setCantidad(200); break;
                case "1.0":    c.setCantidad(300); break;
                case "0.5":    c.setCantidad(100); break;
            }
        }
        
        dao.saveAll(inventarioActual);
        return "Cajero restaurado al límite inicial de $12,550.00 MXN. No se puede exceder esta cantidad.";
    }
}