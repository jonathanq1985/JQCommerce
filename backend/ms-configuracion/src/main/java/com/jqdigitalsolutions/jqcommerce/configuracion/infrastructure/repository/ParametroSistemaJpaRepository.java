package com.jqdigitalsolutions.jqcommerce.configuracion.infrastructure.repository;

import com.jqdigitalsolutions.jqcommerce.configuracion.infrastructure.entity.ParametroSistemaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParametroSistemaJpaRepository   extends JpaRepository<ParametroSistemaEntity, Long> {

    Optional<ParametroSistemaEntity> findByCodigo(String codigo);
}
