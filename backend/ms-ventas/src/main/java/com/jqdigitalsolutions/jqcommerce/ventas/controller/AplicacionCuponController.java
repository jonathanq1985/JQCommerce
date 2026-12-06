package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.AplicacionCuponRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.AplicacionCuponResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.AplicacionCuponEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.AplicacionCuponService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/aplicaciones-cupon")
public class AplicacionCuponController {

    private final AplicacionCuponService service;

    public AplicacionCuponController(
            AplicacionCuponService service) {

        this.service = service;

    }

    @PostMapping
    public AplicacionCuponResponse registrar(
            @RequestBody AplicacionCuponRequest request) {

        AplicacionCuponEntity entity =
                AplicacionCuponEntity.builder()
                        .idCarrito(request.idCarrito())
                        .idClienteCupon(
                                request.idClienteCupon()
                        )
                        .porcentajeDescuento(
                                request.porcentajeDescuento()
                        )
                        .montoDescuento(
                                request.montoDescuento()
                        )
                        .build();

        AplicacionCuponEntity guardado =
                service.registrar(entity);

        return new AplicacionCuponResponse(
                guardado.getIdAplicacionCupon(),
                guardado.getIdCarrito(),
                guardado.getIdClienteCupon(),
                guardado.getPorcentajeDescuento(),
                guardado.getMontoDescuento(),
                guardado.getFechaAplicacion(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<AplicacionCuponResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new AplicacionCuponResponse(
                                entity.getIdAplicacionCupon(),
                                entity.getIdCarrito(),
                                entity.getIdClienteCupon(),
                                entity.getPorcentajeDescuento(),
                                entity.getMontoDescuento(),
                                entity.getFechaAplicacion(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public AplicacionCuponResponse buscarPorId(
            @PathVariable Long id) {

        AplicacionCuponEntity entity =
                service.buscarPorId(id);

        return new AplicacionCuponResponse(
                entity.getIdAplicacionCupon(),
                entity.getIdCarrito(),
                entity.getIdClienteCupon(),
                entity.getPorcentajeDescuento(),
                entity.getMontoDescuento(),
                entity.getFechaAplicacion(),
                entity.getEstado()
        );

    }

    @PutMapping("/{id}")
    public AplicacionCuponResponse actualizar(
            @PathVariable Long id,
            @RequestBody AplicacionCuponRequest request) {

        AplicacionCuponEntity entity =
                AplicacionCuponEntity.builder()
                        .idCarrito(request.idCarrito())
                        .idClienteCupon(
                                request.idClienteCupon()
                        )
                        .porcentajeDescuento(
                                request.porcentajeDescuento()
                        )
                        .montoDescuento(
                                request.montoDescuento()
                        )
                        .build();

        AplicacionCuponEntity actualizado =
                service.actualizar(id, entity);

        return new AplicacionCuponResponse(
                actualizado.getIdAplicacionCupon(),
                actualizado.getIdCarrito(),
                actualizado.getIdClienteCupon(),
                actualizado.getPorcentajeDescuento(),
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