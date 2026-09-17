package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class DesactivarProductoUseCase {

    private final ProductoRepositoryPort productoRepositoryPort;

    public DesactivarProductoUseCase(
            ProductoRepositoryPort productoRepositoryPort) {

        this.productoRepositoryPort = productoRepositoryPort;

    }

    public void ejecutar(Long idProducto) {

        productoRepositoryPort.desactivar(idProducto);

    }

}