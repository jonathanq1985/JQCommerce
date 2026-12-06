package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.MotivoNotaCreditoRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.MotivoNotaCreditoResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.MotivoNotaCreditoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.MotivoNotaCreditoService;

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
@RequestMapping("/api/v1/motivos-nota-credito")
public class MotivoNotaCreditoController {

    private final MotivoNotaCreditoService service;

    public MotivoNotaCreditoController(MotivoNotaCreditoService service) {

        this.service = service;

    }

    @PostMapping
    public MotivoNotaCreditoResponse registrar(
            @RequestBody MotivoNotaCreditoRequest request) {

        MotivoNotaCreditoEntity entity =
                MotivoNotaCreditoEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .build();

        MotivoNotaCreditoEntity guardado = service.registrar(entity);
        return new MotivoNotaCreditoResponse(
                guardado.getIdMotivoNotaCredito(),
                guardado.getCodigo(),
                guardado.getNombre(),
                guardado.getDescripcion(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<MotivoNotaCreditoResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new MotivoNotaCreditoResponse(
                                entity.getIdMotivoNotaCredito(),
                                entity.getCodigo(),
                                entity.getNombre(),
                                entity.getDescripcion(),
                                entity.getEstado()
                        )
                )
                .toList();
    }

    @GetMapping("/{id}")
    public MotivoNotaCreditoResponse buscarPorId(
            @PathVariable Long id) {

        MotivoNotaCreditoEntity entity =service.buscarPorId(id);

        return new MotivoNotaCreditoResponse(
                entity.getIdMotivoNotaCredito(),
                entity.getCodigo(),
                entity.getNombre(),
                entity.getDescripcion(),
                entity.getEstado()
        );

    }

    @PutMapping("/{id}")
    public MotivoNotaCreditoResponse actualizar(
            @PathVariable Long id,
            @RequestBody MotivoNotaCreditoRequest request) {

        MotivoNotaCreditoEntity entity =
                MotivoNotaCreditoEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .build();

        MotivoNotaCreditoEntity actualizado = service.actualizar(id, entity);
        return new MotivoNotaCreditoResponse(
                actualizado.getIdMotivoNotaCredito(),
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