package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.MetodoPagoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MetodoPagoRepository
        extends JpaRepository<MetodoPagoEntity, Long> {
}