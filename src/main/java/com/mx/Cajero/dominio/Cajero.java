package com.mx.Cajero.dominio;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "inventario_cajero")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cajero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String tipo; 
    private Double valor;
    private Integer cantidad;
    
}