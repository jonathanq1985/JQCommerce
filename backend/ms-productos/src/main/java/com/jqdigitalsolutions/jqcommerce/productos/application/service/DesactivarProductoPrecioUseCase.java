package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoPrecioRepositoryPort;
import org.springframework.stereotype.Service;

/**
 * Caso de uso responsable de la desactivacion
 * logica de precios de productos.
 */
@Service
public class DesactivarProductoPrecioUseCase {

    private final ProductoPrecioRepositoryPort productoPrecioRepositoryPort;

    public DesactivarProductoPrecioUseCase(
            ProductoPrecioRepositoryPort productoPrecioRepositoryPort) {

        this.productoPrecioRepositoryPort = productoPrecioRepositoryPort;

    }

    public void ejecutar(Long idPrecio) {

        productoPrecioRepositoryPort.desactivar(idPrecio);

    }

}