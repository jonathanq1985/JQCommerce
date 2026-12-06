package com.jqdigitalsolutions.jqcommerce.clientes.controller;

import com.jqdigitalsolutions.jqcommerce.clientes.dto.CuponRequest;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.CuponResponse;
import com.jqdigitalsolutions.jqcommerce.clientes.entity.CuponEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.service.CuponService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import java.util.List;

@RestController
@RequestMapping("/api/v1/cupones")
public class CuponController {

    private final CuponService service;

    public CuponController(
            CuponService service) {

        this.service = service;

    }

    @PostMapping
    public CuponResponse registrar(
            @RequestBody CuponRequest request) {

        CuponEntity entity =
                CuponEntity.builder()
                        .codigo(request.codigo())
                        .descripcion(request.descripcion())
                        .porcentajeDescuento(
                                request.porcentajeDescuento()
                        )
                        .fechaInicio(request.fechaInicio())
                        .fechaFin(request.fechaFin())
                        .cantidadMaxima(
                                request.cantidadMaxima()
                        )
                        .build();

        CuponEntity guardado =
                service.registrar(entity);

        return new CuponResponse(
                guardado.getIdCupon(),
                guardado.getCodigo(),
                guardado.getDescripcion(),
                guardado.getPorcentajeDescuento(),
                guardado.getFechaInicio(),
                guardado.getFechaFin(),
                guardado.getCantidadMaxima(),
                guardado.getCantidadUtilizada(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<CuponResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new CuponResponse(
                                entity.getIdCupon(),
                                entity.getCodigo(),
                                entity.getDescripcion(),
                                entity.getPorcentajeDescuento(),
                                entity.getFechaInicio(),
                                entity.getFechaFin(),
                                entity.getCantidadMaxima(),
                                entity.getCantidadUtilizada(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public CuponResponse buscarPorId(
            @PathVariable Long id) {

        CuponEntity entity =
                service.buscarPorId(id);

        return new CuponResponse(
                entity.getIdCupon(),
                entity.getCodigo(),
                entity.getDescripcion(),
                entity.getPorcentajeDescuento(),
                entity.getFechaInicio(),
                entity.getFechaFin(),
                entity.getCantidadMaxima(),
                entity.getCantidadUtilizada(),
                entity.getEstado()
        );

    }
    @PutMapping("/{id}")
    public CuponResponse actualizar(
            @PathVariable Long id,
            @RequestBody CuponRequest request) {

        CuponEntity entity =
                CuponEntity.builder()
                        .codigo(request.codigo())
                        .descripcion(request.descripcion())
                        .porcentajeDescuento(
                                request.porcentajeDescuento()
                        )
                        .fechaInicio(request.fechaInicio())
                        .fechaFin(request.fechaFin())
                        .cantidadMaxima(
                                request.cantidadMaxima()
                        )
                        .build();

        CuponEntity actualizado =
                service.actualizar(id, entity);

        return new CuponResponse(
                actualizado.getIdCupon(),
                actualizado.getCodigo(),
                actualizado.getDescripcion(),
                actualizado.getPorcentajeDescuento(),
                actualizado.getFechaInicio(),
                actualizado.getFechaFin(),
                actualizado.getCantidadMaxima(),
                actualizado.getCantidadUtilizada(),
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