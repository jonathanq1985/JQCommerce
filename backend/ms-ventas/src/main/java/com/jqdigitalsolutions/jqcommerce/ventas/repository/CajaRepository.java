package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.CajaEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CajaRepository
        extends JpaRepository<CajaEntity, Long> {
}