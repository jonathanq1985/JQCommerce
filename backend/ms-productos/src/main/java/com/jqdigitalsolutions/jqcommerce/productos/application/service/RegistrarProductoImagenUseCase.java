package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoImagen;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoImagenRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class RegistrarProductoImagenUseCase {

    private final ProductoImagenRepositoryPort productoImagenRepositoryPort;

    public RegistrarProductoImagenUseCase(
            ProductoImagenRepositoryPort productoImagenRepositoryPort) {

        this.productoImagenRepositoryPort =
                productoImagenRepositoryPort;

    }

    public ProductoImagen ejecutar(
            ProductoImagen productoImagen) {

        productoImagen.setEstado(true);

        return productoImagenRepositoryPort.guardar(
                productoImagen
        );

    }

}