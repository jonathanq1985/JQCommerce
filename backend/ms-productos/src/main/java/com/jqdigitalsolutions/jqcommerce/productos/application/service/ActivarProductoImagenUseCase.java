package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoImagenRepositoryPort;
import org.springframework.stereotype.Service;

/**
 * Caso de uso responsable de la
 * activación lógica de imágenes
 * asociadas a productos.
 */
@Service
public class ActivarProductoImagenUseCase {

    private final ProductoImagenRepositoryPort
            productoImagenRepositoryPort;

    public ActivarProductoImagenUseCase(
            ProductoImagenRepositoryPort productoImagenRepositoryPort) {

        this.productoImagenRepositoryPort =
                productoImagenRepositoryPort;

    }

    /**
     * Activa una imagen previamente
     * desactivada.
     *
     * @param idImagen identificador de la imagen
     */
    public void ejecutar(Long idImagen) {

        productoImagenRepositoryPort
                .activar(idImagen);

    }

}