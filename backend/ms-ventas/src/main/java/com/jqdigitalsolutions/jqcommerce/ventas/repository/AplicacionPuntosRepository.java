package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.AplicacionPuntosEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AplicacionPuntosRepository extends JpaRepository<AplicacionPuntosEntity, Long> {

    Optional<AplicacionPuntosEntity> findByIdCarrito(Long idCarrito);
}