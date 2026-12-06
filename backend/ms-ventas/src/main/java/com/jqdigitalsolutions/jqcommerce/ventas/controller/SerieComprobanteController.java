package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.SerieComprobanteRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.SerieComprobanteResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.SerieComprobanteEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.SerieComprobanteService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/series-comprobante")
public class SerieComprobanteController {

    private final SerieComprobanteService service;

    public SerieComprobanteController(SerieComprobanteService service) {
        this.service = service;
    }

    @PostMapping
    public SerieComprobanteResponse registrar(@RequestBody SerieComprobanteRequest request) {

        SerieComprobanteEntity entity =
                SerieComprobanteEntity.builder()
                        .idTipoComprobante(request.idTipoComprobante())
                        .serie(request.serie())
                        .build();

        SerieComprobanteEntity guardado = service.registrar(entity);

        return new SerieComprobanteResponse(
                guardado.getIdSerieComprobante(),
                guardado.getIdTipoComprobante(),
                guardado.getSerie(),
                guardado.getCorrelativoActual(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<SerieComprobanteResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new SerieComprobanteResponse(
                                entity.getIdSerieComprobante(),
                                entity.getIdTipoComprobante(),
                                entity.getSerie(),
                                entity.getCorrelativoActual(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public SerieComprobanteResponse buscarPorId(
            @PathVariable Long id) {

        SerieComprobanteEntity entity =
                service.buscarPorId(id);

        return new SerieComprobanteResponse(
                entity.getIdSerieComprobante(),
                entity.getIdTipoComprobante(),
                entity.getSerie(),
                entity.getCorrelativoActual(),
                entity.getEstado()
        );

    }

}