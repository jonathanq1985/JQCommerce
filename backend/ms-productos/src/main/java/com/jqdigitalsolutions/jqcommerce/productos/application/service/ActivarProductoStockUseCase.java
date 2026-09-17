package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoStockRepositoryPort;
import org.springframework.stereotype.Service;

/**
 * Activa logicamente un stock.
 */
@Service
public class ActivarProductoStockUseCase {

    private final ProductoStockRepositoryPort productoStockRepositoryPort;

    public ActivarProductoStockUseCase(
            ProductoStockRepositoryPort productoStockRepositoryPort) {
        this.productoStockRepositoryPort = productoStockRepositoryPort;
    }

    public void ejecutar(Long idStock) {
        productoStockRepositoryPort.activar(idStock);

    }
}