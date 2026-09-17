package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoStock;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoStockRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class RegistrarProductoStockUseCase {

    private final ProductoStockRepositoryPort productoStockRepositoryPort;

    public RegistrarProductoStockUseCase(
            ProductoStockRepositoryPort productoStockRepositoryPort) {
        this.productoStockRepositoryPort = productoStockRepositoryPort;
    }

    public ProductoStock ejecutar(ProductoStock productoStock) {
        productoStock.setEstado(true);
        return productoStockRepositoryPort.guardar(productoStock);

    }

}