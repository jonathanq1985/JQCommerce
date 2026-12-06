package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.TipoComprobanteRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.TipoComprobanteResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.TipoComprobanteEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.TipoComprobanteService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tipos-comprobante")
public class TipoComprobanteController {

    private final TipoComprobanteService service;

    public TipoComprobanteController(TipoComprobanteService service) {

        this.service = service;

    }

    @PostMapping
    public TipoComprobanteResponse registrar(@RequestBody TipoComprobanteRequest request) {

        TipoComprobanteEntity entity =
                TipoComprobanteEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .build();

        TipoComprobanteEntity guardado = service.registrar(entity);

        return new TipoComprobanteResponse(
                guardado.getIdTipoComprobante(),
                guardado.getCodigo(),
                guardado.getNombre(),
                guardado.getDescripcion(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<TipoComprobanteResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new TipoComprobanteResponse(
                                entity.getIdTipoComprobante(),
                                entity.getCodigo(),
                                entity.getNombre(),
                                entity.getDescripcion(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public TipoComprobanteResponse buscarPorId(
            @PathVariable Long id) {

        TipoComprobanteEntity entity =
                service.buscarPorId(id);

        return new TipoComprobanteResponse(
                entity.getIdTipoComprobante(),
                entity.getCodigo(),
                entity.getNombre(),
                entity.getDescripcion(),
                entity.getEstado()
        );

    }

}