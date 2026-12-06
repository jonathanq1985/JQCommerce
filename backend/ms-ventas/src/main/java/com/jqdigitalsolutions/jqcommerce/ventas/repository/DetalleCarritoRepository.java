package com.jqdigitalsolutions.jqcommerce.ventas.repository;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.DetalleCarritoEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetalleCarritoRepository
        extends JpaRepository<DetalleCarritoEntity, Long> {

    List<DetalleCarritoEntity> findByIdCarrito(Long idCarrito);

}