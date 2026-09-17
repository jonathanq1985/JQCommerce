package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Producto;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class ActualizarProductoUseCase {

    private final ProductoRepositoryPort productoRepositoryPort;

    public ActualizarProductoUseCase(
            ProductoRepositoryPort productoRepositoryPort) {

        this.productoRepositoryPort = productoRepositoryPort;

    }

    public Producto ejecutar(Producto producto) {

        return productoRepositoryPort.actualizar(producto);

    }

}