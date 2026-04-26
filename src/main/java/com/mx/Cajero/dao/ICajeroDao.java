package com.mx.Cajero.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.Cajero.dominio.Cajero;

public interface ICajeroDao extends JpaRepository<Cajero, Integer> {
}