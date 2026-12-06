package com.jqdigitalsolutions.jqcommerce.clientes.repository;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.ClienteCuponEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteCuponRepository
        extends JpaRepository<ClienteCuponEntity, Long> {
}