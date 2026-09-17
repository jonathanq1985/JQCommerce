package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class ActivarProductoUseCase {

    private final ProductoRepositoryPort productoRepositoryPort;

    public ActivarProductoUseCase(
            ProductoRepositoryPort productoRepositoryPort) {

        this.productoRepositoryPort = productoRepositoryPort;

    }

    public void ejecutar(Long idProducto) {

        productoRepositoryPort.activar(idProducto);

    }

}