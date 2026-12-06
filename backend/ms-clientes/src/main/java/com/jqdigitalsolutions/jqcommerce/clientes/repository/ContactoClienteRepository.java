package com.jqdigitalsolutions.jqcommerce.clientes.repository;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.ContactoClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactoClienteRepository  extends JpaRepository<ContactoClienteEntity, Long> {
}