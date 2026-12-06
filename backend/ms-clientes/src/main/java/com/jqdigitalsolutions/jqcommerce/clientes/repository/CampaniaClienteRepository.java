package com.jqdigitalsolutions.jqcommerce.clientes.repository;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.CampaniaClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampaniaClienteRepository
        extends JpaRepository<CampaniaClienteEntity, Long> {
}
