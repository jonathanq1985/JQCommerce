package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.AplicacionCuponEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AplicacionCuponRepository
        extends JpaRepository<AplicacionCuponEntity, Long> {

    Optional<AplicacionCuponEntity> findByIdCarrito(Long idCarrito);

}