package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.MovimientoCajaEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimientoCajaRepository
        extends JpaRepository<MovimientoCajaEntity, Long> {
}