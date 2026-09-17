package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoImagenRepositoryPort;
import org.springframework.stereotype.Service;

/**
 * Caso de uso responsable de la
 * desactivación lógica de imágenes.
 */
@Service
public class DesactivarProductoImagenUseCase {

    private final ProductoImagenRepositoryPort productoImagenRepositoryPort;

    public DesactivarProductoImagenUseCase(
            ProductoImagenRepositoryPort productoImagenRepositoryPort) {

        this.productoImagenRepositoryPort =
                productoImagenRepositoryPort;

    }

    public void ejecutar(Long idImagen) {

        productoImagenRepositoryPort.desactivar(idImagen);

    }

}