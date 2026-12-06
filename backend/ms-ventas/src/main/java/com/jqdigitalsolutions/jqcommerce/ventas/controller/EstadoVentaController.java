package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.EstadoVentaRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.EstadoVentaResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.EstadoVentaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.EstadoVentaService;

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
@RequestMapping("/api/v1/estados-venta")
public class EstadoVentaController {

    private final EstadoVentaService service;
    public EstadoVentaController(EstadoVentaService service) {
        this.service = service;
    }

    @PostMapping
    public EstadoVentaResponse registrar(@RequestBody EstadoVentaRequest request) {

        EstadoVentaEntity entity =
                EstadoVentaEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .build();

        EstadoVentaEntity guardado = service.registrar(entity);

        return new EstadoVentaResponse(
                guardado.getIdEstadoVenta(),
                guardado.getCodigo(),
                guardado.getNombre(),
                guardado.getDescripcion(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<EstadoVentaResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new EstadoVentaResponse(
                                entity.getIdEstadoVenta(),
                                entity.getCodigo(),
                                entity.getNombre(),
                                entity.getDescripcion(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public EstadoVentaResponse buscarPorId(
            @PathVariable Long id) {

        EstadoVentaEntity entity = service.buscarPorId(id);
        return new EstadoVentaResponse(
                entity.getIdEstadoVenta(),
                entity.getCodigo(),
                entity.getNombre(),
                entity.getDescripcion(),
                entity.getEstado()
        );

    }

    @PutMapping("/{id}")
    public EstadoVentaResponse actualizar(@PathVariable Long id,@RequestBody EstadoVentaRequest request) {

        EstadoVentaEntity entity =
                EstadoVentaEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .build();

        EstadoVentaEntity actualizado =
                service.actualizar(id, entity);

        return new EstadoVentaResponse(
                actualizado.getIdEstadoVenta(),
                actualizado.getCodigo(),
                actualizado.getNombre(),
                actualizado.getDescripcion(),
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