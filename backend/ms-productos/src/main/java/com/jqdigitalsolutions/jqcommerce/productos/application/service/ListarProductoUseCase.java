package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Producto;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarProductoUseCase {

    private final ProductoRepositoryPort productoRepositoryPort;

    public ListarProductoUseCase(
            ProductoRepositoryPort productoRepositoryPort) {

        this.productoRepositoryPort =
                productoRepositoryPort;

    }

    public List<Producto> ejecutar() {

        return productoRepositoryPort.listar();

    }

}