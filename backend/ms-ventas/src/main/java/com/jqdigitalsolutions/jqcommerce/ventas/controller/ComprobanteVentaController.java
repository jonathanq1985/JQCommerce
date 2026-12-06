package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.ComprobanteVentaRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.ComprobanteVentaResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.ComprobanteVentaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.ComprobanteVentaService;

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
@RequestMapping("/api/v1/comprobantes-venta")
public class ComprobanteVentaController {

    private final ComprobanteVentaService service;

    public ComprobanteVentaController(
            ComprobanteVentaService service) {

        this.service = service;

    }

    @PostMapping
    public ComprobanteVentaResponse registrar(
            @RequestBody ComprobanteVentaRequest request) {

        ComprobanteVentaEntity entity =
                ComprobanteVentaEntity.builder()
                        .idVenta(request.idVenta())
                        .idTipoComprobante(
                                request.idTipoComprobante()
                        )
                        .idSerieComprobante(
                                request.idSerieComprobante()
                        )
                        .numero(request.numero())
                        .build();

        ComprobanteVentaEntity guardado =
                service.registrar(entity);

        return new ComprobanteVentaResponse(
                guardado.getIdComprobanteVenta(),
                guardado.getIdVenta(),
                guardado.getIdTipoComprobante(),
                guardado.getIdSerieComprobante(),
                guardado.getNumero(),
                guardado.getFechaEmision(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<ComprobanteVentaResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new ComprobanteVentaResponse(
                                entity.getIdComprobanteVenta(),
                                entity.getIdVenta(),
                                entity.getIdTipoComprobante(),
                                entity.getIdSerieComprobante(),
                                entity.getNumero(),
                                entity.getFechaEmision(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public ComprobanteVentaResponse buscarPorId(
            @PathVariable Long id) {

        ComprobanteVentaEntity entity =
                service.buscarPorId(id);

        return new ComprobanteVentaResponse(
                entity.getIdComprobanteVenta(),
                entity.getIdVenta(),
                entity.getIdTipoComprobante(),
                entity.getIdSerieComprobante(),
                entity.getNumero(),
                entity.getFechaEmision(),
                entity.getEstado()
        );

    }

    @PutMapping("/{id}")
    public ComprobanteVentaResponse actualizar(
            @PathVariable Long id,
            @RequestBody ComprobanteVentaRequest request) {

        ComprobanteVentaEntity entity =
                ComprobanteVentaEntity.builder()
                        .idVenta(request.idVenta())
                        .idTipoComprobante(
                                request.idTipoComprobante()
                        )
                        .idSerieComprobante(
                                request.idSerieComprobante()
                        )
                        .numero(request.numero())
                        .build();

        ComprobanteVentaEntity actualizado =
                service.actualizar(id, entity);

        return new ComprobanteVentaResponse(
                actualizado.getIdComprobanteVenta(),
                actualizado.getIdVenta(),
                actualizado.getIdTipoComprobante(),
                actualizado.getIdSerieComprobante(),
                actualizado.getNumero(),
                actualizado.getFechaEmision(),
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