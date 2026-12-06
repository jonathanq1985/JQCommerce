package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.VentaMetodoPagoEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaMetodoPagoRepository
        extends JpaRepository<VentaMetodoPagoEntity, Long> {
}
