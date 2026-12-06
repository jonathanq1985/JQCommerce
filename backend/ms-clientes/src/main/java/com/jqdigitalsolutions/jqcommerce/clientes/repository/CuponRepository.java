package com.jqdigitalsolutions.jqcommerce.clientes.repository;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.CuponEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuponRepository
        extends JpaRepository<CuponEntity, Long> {
}