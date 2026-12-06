package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.TipoComprobanteEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoComprobanteRepository
        extends JpaRepository<TipoComprobanteEntity, Long> {
}