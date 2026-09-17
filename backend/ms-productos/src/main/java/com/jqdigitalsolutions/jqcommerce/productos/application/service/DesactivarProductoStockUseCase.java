package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoStockRepositoryPort;
import org.springframework.stereotype.Service;

/**
 * Desactiva logicamente un stock.
 */
@Service
public class DesactivarProductoStockUseCase {

    private final ProductoStockRepositoryPort productoStockRepositoryPort;

    public DesactivarProductoStockUseCase(
            ProductoStockRepositoryPort productoStockRepositoryPort) {

        this.productoStockRepositoryPort = productoStockRepositoryPort;

    }

    public void ejecutar(Long idStock) {

        productoStockRepositoryPort.desactivar(idStock);

    }

}