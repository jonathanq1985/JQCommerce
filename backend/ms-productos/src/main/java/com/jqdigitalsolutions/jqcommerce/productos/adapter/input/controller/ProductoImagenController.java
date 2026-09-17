package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.controller;

import com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto.ProductoImagenRequest;
import com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto.ProductoImagenResponse;
import com.jqdigitalsolutions.jqcommerce.productos.application.service.*;
import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoImagen;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST responsable de la gestión
 * de imágenes asociadas a los productos.
 *
 * Permite:
 * - Registrar imágenes
 * - Consultar imágenes
 * - Consultar imagen por identificador
 */
@RestController
@RequestMapping("/api/v1/productos-imagenes")
public class ProductoImagenController {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    ProductoImagenController.class
            );

    private final RegistrarProductoImagenUseCase
            registrarProductoImagenUseCase;

    private final ListarProductoImagenUseCase
            listarProductoImagenUseCase;

    private final BuscarProductoImagenPorIdUseCase
            buscarProductoImagenPorIdUseCase;
    private final ActualizarProductoImagenUseCase
            actualizarProductoImagenUseCase;

    private final DesactivarProductoImagenUseCase
            desactivarProductoImagenUseCase;

    private final ActivarProductoImagenUseCase
            activarProductoImagenUseCase;
    public ProductoImagenController(
            RegistrarProductoImagenUseCase registrarProductoImagenUseCase,
            ListarProductoImagenUseCase listarProductoImagenUseCase,
            BuscarProductoImagenPorIdUseCase buscarProductoImagenPorIdUseCase,
            ActualizarProductoImagenUseCase actualizarProductoImagenUseCase,
            DesactivarProductoImagenUseCase desactivarProductoImagenUseCase,
            ActivarProductoImagenUseCase activarProductoImagenUseCase) {

        this.registrarProductoImagenUseCase =
                registrarProductoImagenUseCase;

        this.listarProductoImagenUseCase =
                listarProductoImagenUseCase;

        this.buscarProductoImagenPorIdUseCase =
                buscarProductoImagenPorIdUseCase;

        this.actualizarProductoImagenUseCase =
                actualizarProductoImagenUseCase;

        this.desactivarProductoImagenUseCase =
                desactivarProductoImagenUseCase;

        this.activarProductoImagenUseCase =
                activarProductoImagenUseCase;

    }

    /**
     * Registra una imagen para un producto.
     */
    @PostMapping
    public ProductoImagenResponse registrarProductoImagen(
            @RequestBody ProductoImagenRequest request) {

        LOGGER.info(
                "Registrando imagen para producto {}",
                request.productoId()
        );

        ProductoImagen productoImagen =
                new ProductoImagen();

        productoImagen.setProductoId(
                request.productoId()
        );

        productoImagen.setNombreArchivo(
                request.nombreArchivo()
        );

        productoImagen.setRutaArchivo(
                request.rutaArchivo()
        );

        productoImagen.setImagenPrincipal(
                request.imagenPrincipal()
        );

        ProductoImagen guardada =
                registrarProductoImagenUseCase
                        .ejecutar(productoImagen);

        return new ProductoImagenResponse(
                guardada.getIdImagen(),
                guardada.getProductoId(),
                guardada.getNombreArchivo(),
                guardada.getRutaArchivo(),
                guardada.getImagenPrincipal(),
                guardada.getEstado()
        );

    }

    /**
     * Obtiene el listado de imágenes.
     */
    @GetMapping
    public List<ProductoImagenResponse> listarImagenes() {

        LOGGER.info("Consultando listado de imagenes");

        List<ProductoImagen> imagenes =listarProductoImagenUseCase.ejecutar();
        return imagenes.stream()
                .map(imagen ->
                        new ProductoImagenResponse(
                                imagen.getIdImagen(),
                                imagen.getProductoId(),
                                imagen.getNombreArchivo(),
                                imagen.getRutaArchivo(),
                                imagen.getImagenPrincipal(),
                                imagen.getEstado()
                        )
                )
                .toList();

    }

    /**
     * Obtiene una imagen por identificador.
     */
    @GetMapping("/{id}")
    public ProductoImagenResponse buscarPorId(@PathVariable Long id) {

        LOGGER.info("Consultando imagen con id {}", id);

        ProductoImagen imagen =
                buscarProductoImagenPorIdUseCase
                        .ejecutar(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Imagen no encontrada"
                                ));

        return new ProductoImagenResponse(
                imagen.getIdImagen(),
                imagen.getProductoId(),
                imagen.getNombreArchivo(),
                imagen.getRutaArchivo(),
                imagen.getImagenPrincipal(),
                imagen.getEstado()
        );

    }
    /**
     * Actualiza la informacion de una imagen.
     */
    @PutMapping("/{id}")
    public ProductoImagenResponse actualizarImagen( @PathVariable Long id,
            @RequestBody ProductoImagenRequest request) {

        LOGGER.info("Actualizando imagen con id {}", id);

        ProductoImagen imagen = new ProductoImagen();

        imagen.setIdImagen(id);
        imagen.setProductoId(request.productoId());
        imagen.setNombreArchivo(request.nombreArchivo());
        imagen.setRutaArchivo(request.rutaArchivo());
        imagen.setImagenPrincipal(request.imagenPrincipal());

        ProductoImagen actualizada =
                actualizarProductoImagenUseCase
                        .ejecutar(imagen);

        return new ProductoImagenResponse(
                actualizada.getIdImagen(),
                actualizada.getProductoId(),
                actualizada.getNombreArchivo(),
                actualizada.getRutaArchivo(),
                actualizada.getImagenPrincipal(),
                actualizada.getEstado()
        );

    }
    /**
     * Realiza una desactivacion logica
     * de una imagen.
     */
    @PatchMapping("/{id}/desactivar")
    public void desactivarImagen( @PathVariable Long id) {
        LOGGER.info("Desactivando imagen con id {}", id);
        desactivarProductoImagenUseCase.ejecutar(id);
    }
    /**
     * Realiza una activacion logica
     * de una imagen.
     */
    @PatchMapping("/{id}/activar")
    public void activarImagen(
            @PathVariable Long id) {

        LOGGER.info("Activando imagen con id {}", id);

        activarProductoImagenUseCase.ejecutar(id);

    }


}