package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Producto;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BuscarProductoPorIdUseCase {

    private final ProductoRepositoryPort productoRepositoryPort;

    public BuscarProductoPorIdUseCase(
            ProductoRepositoryPort productoRepositoryPort) {

        this.productoRepositoryPort = productoRepositoryPort;

    }

    public Optional<Producto> ejecutar(Long idProducto) {

        return productoRepositoryPort.buscarPorId(idProducto);

    }

}