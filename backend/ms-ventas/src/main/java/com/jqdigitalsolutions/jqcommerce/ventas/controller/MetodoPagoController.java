package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.MetodoPagoRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.MetodoPagoResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.MetodoPagoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.MetodoPagoService;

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
@RequestMapping("/api/v1/metodos-pago")
public class MetodoPagoController {

    private final MetodoPagoService service;

    public MetodoPagoController(
            MetodoPagoService service) {

        this.service = service;

    }

    @PostMapping
    public MetodoPagoResponse registrar(
            @RequestBody MetodoPagoRequest request) {

        MetodoPagoEntity entity =
                MetodoPagoEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .build();

        MetodoPagoEntity guardado =
                service.registrar(entity);

        return new MetodoPagoResponse(
                guardado.getIdMetodoPago(),
                guardado.getCodigo(),
                guardado.getNombre(),
                guardado.getDescripcion(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<MetodoPagoResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new MetodoPagoResponse(
                                entity.getIdMetodoPago(),
                                entity.getCodigo(),
                                entity.getNombre(),
                                entity.getDescripcion(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public MetodoPagoResponse buscarPorId(
            @PathVariable Long id) {

        MetodoPagoEntity entity =
                service.buscarPorId(id);

        return new MetodoPagoResponse(
                entity.getIdMetodoPago(),
                entity.getCodigo(),
                entity.getNombre(),
                entity.getDescripcion(),
                entity.getEstado()
        );

    }
    @PutMapping("/{id}")
    public MetodoPagoResponse actualizar(
            @PathVariable Long id,
            @RequestBody MetodoPagoRequest request) {

        MetodoPagoEntity entity =
                MetodoPagoEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .build();

        MetodoPagoEntity actualizado =
                service.actualizar(id, entity);

        return new MetodoPagoResponse(
                actualizado.getIdMetodoPago(),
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