package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.EstadoVentaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstadoVentaRepository
        extends JpaRepository<EstadoVentaEntity, Long> {
}