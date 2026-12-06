package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.CarritoEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CarritoRepository
        extends JpaRepository<CarritoEntity, Long> {
}