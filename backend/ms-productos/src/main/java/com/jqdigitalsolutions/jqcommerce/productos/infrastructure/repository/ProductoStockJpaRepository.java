package com.jqdigitalsolutions.jqcommerce.productos.infrastructure.repository;

import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.entity.ProductoStockEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoStockJpaRepository
        extends JpaRepository<ProductoStockEntity, Long> {
}