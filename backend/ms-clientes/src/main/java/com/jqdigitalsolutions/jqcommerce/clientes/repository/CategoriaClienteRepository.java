package com.jqdigitalsolutions.jqcommerce.clientes.repository;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.CategoriaClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaClienteRepository
        extends JpaRepository<CategoriaClienteEntity, Long> {
}
