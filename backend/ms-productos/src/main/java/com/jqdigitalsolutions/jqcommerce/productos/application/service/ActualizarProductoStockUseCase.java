package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoStock;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoStockRepositoryPort;
import org.springframework.stereotype.Service;

/**
 * Actualiza stock de productos.
 */
@Service
public class ActualizarProductoStockUseCase {

    private final ProductoStockRepositoryPort productoStockRepositoryPort;

    public ActualizarProductoStockUseCase(
            ProductoStockRepositoryPort productoStockRepositoryPort) {

        this.productoStockRepositoryPort = productoStockRepositoryPort;

    }

    public ProductoStock ejecutar(ProductoStock productoStock) {

        return productoStockRepositoryPort.actualizar(productoStock);

    }

}