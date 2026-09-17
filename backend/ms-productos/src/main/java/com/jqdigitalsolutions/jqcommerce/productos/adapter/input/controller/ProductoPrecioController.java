package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.controller;

import com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto.ProductoPrecioRequest;
import com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto.ProductoPrecioResponse;
import com.jqdigitalsolutions.jqcommerce.productos.application.service.RegistrarProductoPrecioUseCase;
import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoPrecio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/productos-precios")
public class ProductoPrecioController {

    private static final Logger LOGGER = LoggerFactory.getLogger( ProductoPrecioController.class);

    private final RegistrarProductoPrecioUseCase
            registrarProductoPrecioUseCase;

    public ProductoPrecioController(
            RegistrarProductoPrecioUseCase registrarProductoPrecioUseCase) {

        this.registrarProductoPrecioUseCase =
                registrarProductoPrecioUseCase;

    }

    @PostMapping
    public ProductoPrecioResponse registrar(
            @RequestBody ProductoPrecioRequest request) {

        LOGGER.info("Registrando precio para producto {}", request.productoId());

        ProductoPrecio precio = new ProductoPrecio();

        precio.setProductoId(request.productoId());
        precio.setPrecio(request.precio());
        precio.setFechaInicio(request.fechaInicio());
        precio.setFechaFin(request.fechaFin());

        ProductoPrecio guardado = registrarProductoPrecioUseCase.ejecutar(precio);

        return new ProductoPrecioResponse(
                guardado.getIdPrecio(),
                guardado.getProductoId(),
                guardado.getPrecio(),
                guardado.getFechaInicio(),
                guardado.getFechaFin(),
                guardado.getEstado()
        );

    }

}