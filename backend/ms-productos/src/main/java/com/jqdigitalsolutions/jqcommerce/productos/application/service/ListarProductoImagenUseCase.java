package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoImagen;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoImagenRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarProductoImagenUseCase {

    private final ProductoImagenRepositoryPort productoImagenRepositoryPort;

    public ListarProductoImagenUseCase(ProductoImagenRepositoryPort productoImagenRepositoryPort) {

        this.productoImagenRepositoryPort =productoImagenRepositoryPort;

    }

    public List<ProductoImagen> ejecutar() {
        return productoImagenRepositoryPort.listar();

    }

}