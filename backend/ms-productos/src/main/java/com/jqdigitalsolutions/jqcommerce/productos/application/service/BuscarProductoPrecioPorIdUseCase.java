package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoPrecio;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoPrecioRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Caso de uso responsable de consultar
 * un precio por identificador.
 */
@Service
public class BuscarProductoPrecioPorIdUseCase {

    private final ProductoPrecioRepositoryPort productoPrecioRepositoryPort;

    public BuscarProductoPrecioPorIdUseCase(
            ProductoPrecioRepositoryPort productoPrecioRepositoryPort) {

        this.productoPrecioRepositoryPort = productoPrecioRepositoryPort;

    }

    public Optional<ProductoPrecio> ejecutar(Long idPrecio) {

        return productoPrecioRepositoryPort.buscarPorId(idPrecio);

    }
}
