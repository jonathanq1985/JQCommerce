package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.UnidadMedidaRepositoryPort;
import org.springframework.stereotype.Service;

/**
 * Caso de uso responsable de la activación
 * lógica de unidades de medida.
 */
@Service
public class ActivarUnidadMedidaUseCase {

    private final UnidadMedidaRepositoryPort unidadMedidaRepositoryPort;

    public ActivarUnidadMedidaUseCase(UnidadMedidaRepositoryPort unidadMedidaRepositoryPort) {

        this.unidadMedidaRepositoryPort =  unidadMedidaRepositoryPort;

    }

    public void ejecutar(Long idUnidad) {
        unidadMedidaRepositoryPort.activar(idUnidad);
    }

}