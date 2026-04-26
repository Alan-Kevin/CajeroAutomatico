package com.mx.Cajero.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
public class CajeroDto {
	
    private Double montoRetirado;
    
    private List<String> desglose; // Valor de moneda/billete y cuántos se entregan
    
    private String mensaje;
}
