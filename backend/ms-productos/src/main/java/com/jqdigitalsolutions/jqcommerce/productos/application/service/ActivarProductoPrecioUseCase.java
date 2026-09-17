package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoPrecioRepositoryPort;
import org.springframework.stereotype.Service;

/**
 * Caso de uso responsable de la activacion
 * logica de precios de productos.
 */
@Service
public class ActivarProductoPrecioUseCase {

    private final ProductoPrecioRepositoryPort productoPrecioRepositoryPort;

    public ActivarProductoPrecioUseCase(
            ProductoPrecioRepositoryPort productoPrecioRepositoryPort) {

        this.productoPrecioRepositoryPort = productoPrecioRepositoryPort;

    }

    public void ejecutar(Long idPrecio) {

        productoPrecioRepositoryPort.activar(idPrecio);

    }

}