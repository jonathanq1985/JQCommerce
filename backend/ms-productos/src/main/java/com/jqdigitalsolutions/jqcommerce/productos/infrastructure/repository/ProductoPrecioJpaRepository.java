package com.jqdigitalsolutions.jqcommerce.productos.infrastructure.repository;

import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.entity.ProductoPrecioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoPrecioJpaRepository  extends JpaRepository<ProductoPrecioEntity, Long> {
}