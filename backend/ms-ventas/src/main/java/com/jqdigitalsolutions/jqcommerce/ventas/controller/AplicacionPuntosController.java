package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.AplicacionPuntosRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.AplicacionPuntosResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.AplicacionPuntosEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.AplicacionPuntosService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/aplicaciones-puntos")
public class AplicacionPuntosController {

    private final AplicacionPuntosService service;

    public AplicacionPuntosController(
            AplicacionPuntosService service) {

        this.service = service;

    }

    @PostMapping
    public AplicacionPuntosResponse registrar(
            @RequestBody AplicacionPuntosRequest request) {

        AplicacionPuntosEntity entity =
                AplicacionPuntosEntity.builder()
                        .idCarrito(request.idCarrito())
                        .idClientePuntos(
                                request.idClientePuntos()
                        )
                        .puntosCanjeados(
                                request.puntosCanjeados()
                        )
                        .montoDescuento(
                                request.montoDescuento()
                        )
                        .build();

        AplicacionPuntosEntity guardado =
                service.registrar(entity);

        return new AplicacionPuntosResponse(
                guardado.getIdAplicacionPuntos(),
                guardado.getIdCarrito(),
                guardado.getIdClientePuntos(),
                guardado.getPuntosCanjeados(),
                guardado.getMontoDescuento(),
                guardado.getFechaAplicacion(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<AplicacionPuntosResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new AplicacionPuntosResponse(
                                entity.getIdAplicacionPuntos(),
                                entity.getIdCarrito(),
                                entity.getIdClientePuntos(),
                                entity.getPuntosCanjeados(),
                                entity.getMontoDescuento(),
                                entity.getFechaAplicacion(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public AplicacionPuntosResponse buscarPorId(
            @PathVariable Long id) {

        AplicacionPuntosEntity entity =
                service.buscarPorId(id);

        return new AplicacionPuntosResponse(
                entity.getIdAplicacionPuntos(),
                entity.getIdCarrito(),
                entity.getIdClientePuntos(),
                entity.getPuntosCanjeados(),
                entity.getMontoDescuento(),
                entity.getFechaAplicacion(),
                entity.getEstado()
        );

    }

    @PutMapping("/{id}")
    public AplicacionPuntosResponse actualizar(
            @PathVariable Long id,
            @RequestBody AplicacionPuntosRequest request) {

        AplicacionPuntosEntity entity =
                AplicacionPuntosEntity.builder()
                        .idCarrito(request.idCarrito())
                        .idClientePuntos(
                                request.idClientePuntos()
                        )
                        .puntosCanjeados(
                                request.puntosCanjeados()
                        )
                        .montoDescuento(
                                request.montoDescuento()
                        )
                        .build();

        AplicacionPuntosEntity actualizado =
                service.actualizar(id, entity);

        return new AplicacionPuntosResponse(
                actualizado.getIdAplicacionPuntos(),
                actualizado.getIdCarrito(),
                actualizado.getIdClientePuntos(),
                actualizado.getPuntosCanjeados(),
                actualizado.getMontoDescuento(),
                actualizado.getFechaAplicacion(),
                actualizado.getEstado()
        );

    }

    @PatchMapping("/{id}/activar")
    public void activar(
            @PathVariable Long id) {

        service.activar(id);

    }

    @PatchMapping("/{id}/desactivar")
    public void desactivar(
            @PathVariable Long id) {

        service.desactivar(id);

    }

}