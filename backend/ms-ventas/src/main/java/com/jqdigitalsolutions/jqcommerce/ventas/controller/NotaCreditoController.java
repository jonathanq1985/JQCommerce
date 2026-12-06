package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.NotaCreditoRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.NotaCreditoResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.NotaCreditoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.NotaCreditoService;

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
@RequestMapping("/api/v1/notas-credito")
public class NotaCreditoController {

    private final NotaCreditoService service;

    public NotaCreditoController(
            NotaCreditoService service) {

        this.service = service;

    }

    @PostMapping
    public NotaCreditoResponse registrar(
            @RequestBody NotaCreditoRequest request) {

        NotaCreditoEntity entity =
                NotaCreditoEntity.builder()
                        .idComprobanteVenta(
                                request.idComprobanteVenta()
                        )
                        .idMotivoNotaCredito(
                                request.idMotivoNotaCredito()
                        )
                        .monto(request.monto())
                        .observacion(
                                request.observacion()
                        )
                        .build();

        NotaCreditoEntity guardado =
                service.registrar(entity);

        return new NotaCreditoResponse(
                guardado.getIdNotaCredito(),
                guardado.getIdComprobanteVenta(),
                guardado.getIdMotivoNotaCredito(),
                guardado.getFechaEmision(),
                guardado.getMonto(),
                guardado.getObservacion(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<NotaCreditoResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new NotaCreditoResponse(
                                entity.getIdNotaCredito(),
                                entity.getIdComprobanteVenta(),
                                entity.getIdMotivoNotaCredito(),
                                entity.getFechaEmision(),
                                entity.getMonto(),
                                entity.getObservacion(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public NotaCreditoResponse buscarPorId(
            @PathVariable Long id) {

        NotaCreditoEntity entity =
                service.buscarPorId(id);

        return new NotaCreditoResponse(
                entity.getIdNotaCredito(),
                entity.getIdComprobanteVenta(),
                entity.getIdMotivoNotaCredito(),
                entity.getFechaEmision(),
                entity.getMonto(),
                entity.getObservacion(),
                entity.getEstado()
        );

    }

    @PutMapping("/{id}")
    public NotaCreditoResponse actualizar(
            @PathVariable Long id,
            @RequestBody NotaCreditoRequest request) {

        NotaCreditoEntity entity =
                NotaCreditoEntity.builder()
                        .idComprobanteVenta(
                                request.idComprobanteVenta()
                        )
                        .idMotivoNotaCredito(
                                request.idMotivoNotaCredito()
                        )
                        .monto(request.monto())
                        .observacion(
                                request.observacion()
                        )
                        .build();

        NotaCreditoEntity actualizada =
                service.actualizar(id, entity);

        return new NotaCreditoResponse(
                actualizada.getIdNotaCredito(),
                actualizada.getIdComprobanteVenta(),
                actualizada.getIdMotivoNotaCredito(),
                actualizada.getFechaEmision(),
                actualizada.getMonto(),
                actualizada.getObservacion(),
                actualizada.getEstado()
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