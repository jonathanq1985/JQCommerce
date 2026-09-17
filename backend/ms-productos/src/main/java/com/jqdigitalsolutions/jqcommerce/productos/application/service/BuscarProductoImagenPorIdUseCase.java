package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoImagen;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoImagenRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BuscarProductoImagenPorIdUseCase {

    private final ProductoImagenRepositoryPort productoImagenRepositoryPort;

    public BuscarProductoImagenPorIdUseCase(ProductoImagenRepositoryPort productoImagenRepositoryPort) {

        this.productoImagenRepositoryPort = productoImagenRepositoryPort;

    }

    public Optional<ProductoImagen> ejecutar(Long idImagen) {

        return productoImagenRepositoryPort.buscarPorId(idImagen);

    }

}