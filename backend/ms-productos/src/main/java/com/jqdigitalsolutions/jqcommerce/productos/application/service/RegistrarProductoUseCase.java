package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Producto;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class RegistrarProductoUseCase {

    private final ProductoRepositoryPort productoRepositoryPort;

    public RegistrarProductoUseCase(
            ProductoRepositoryPort productoRepositoryPort) {

        this.productoRepositoryPort =
                productoRepositoryPort;

    }

    public Producto ejecutar(Producto producto) {
        producto.setEstado(true);
        return productoRepositoryPort.guardar(producto);
    }

}