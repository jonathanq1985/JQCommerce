package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoImagen;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoImagenRepositoryPort;
import org.springframework.stereotype.Service;

/**
 * Caso de uso responsable de actualizar
 * imágenes asociadas a productos.
 */
@Service
public class ActualizarProductoImagenUseCase {

    private final ProductoImagenRepositoryPort productoImagenRepositoryPort;

    public ActualizarProductoImagenUseCase(
            ProductoImagenRepositoryPort productoImagenRepositoryPort) {

        this.productoImagenRepositoryPort =
                productoImagenRepositoryPort;

    }

    public ProductoImagen ejecutar(
            ProductoImagen productoImagen) {

        return productoImagenRepositoryPort.actualizar(productoImagen);

    }

}