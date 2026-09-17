package com.jqdigitalsolutions.jqcommerce.productos.infrastructure.repository;

import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoJpaRepository extends JpaRepository<ProductoEntity, Long> {

}