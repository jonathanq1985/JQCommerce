package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoPrecio;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoPrecioRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Caso de uso responsable de consultar
 * el listado de precios de productos.
 */
@Service
public class ListarProductoPrecioUseCase {

    private final ProductoPrecioRepositoryPort
            productoPrecioRepositoryPort;

    public ListarProductoPrecioUseCase(
            ProductoPrecioRepositoryPort productoPrecioRepositoryPort) {

        this.productoPrecioRepositoryPort =
                productoPrecioRepositoryPort;

    }

    public List<ProductoPrecio> ejecutar() {

        return productoPrecioRepositoryPort.listar();

    }

}