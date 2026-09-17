package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoPrecio;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoPrecioRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class ActualizarProductoPrecioUseCase {

    private final ProductoPrecioRepositoryPort productoPrecioRepositoryPort;

    public ActualizarProductoPrecioUseCase(
            ProductoPrecioRepositoryPort productoPrecioRepositoryPort) {

        this.productoPrecioRepositoryPort = productoPrecioRepositoryPort;

    }

    public ProductoPrecio ejecutar(
            ProductoPrecio productoPrecio) {

        return productoPrecioRepositoryPort.actualizar(productoPrecio);

    }

}