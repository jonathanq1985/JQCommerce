package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoPrecio;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoPrecioRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class RegistrarProductoPrecioUseCase {

    private final ProductoPrecioRepositoryPort productoPrecioRepositoryPort;

    public RegistrarProductoPrecioUseCase(
            ProductoPrecioRepositoryPort productoPrecioRepositoryPort) {

        this.productoPrecioRepositoryPort = productoPrecioRepositoryPort;

    }

    public ProductoPrecio ejecutar(
            ProductoPrecio productoPrecio) {

        productoPrecio.setEstado(true);

        return productoPrecioRepositoryPort.guardar(
                productoPrecio
        );

    }

}