package com.jqdigitalsolutions.jqcommerce.clientes.repository;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.DireccionClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DireccionClienteRepository
        extends JpaRepository<DireccionClienteEntity, Long> {
}