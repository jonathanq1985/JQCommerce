package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.ComprobanteVentaEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ComprobanteVentaRepository
        extends JpaRepository<ComprobanteVentaEntity, Long> {
}

