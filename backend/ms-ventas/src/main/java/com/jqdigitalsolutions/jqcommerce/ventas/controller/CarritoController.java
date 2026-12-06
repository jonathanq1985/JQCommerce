package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.CarritoRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.CarritoResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.CarritoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.CarritoService;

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
@RequestMapping("/api/v1/carritos")
public class CarritoController {

    private final CarritoService service;

    public CarritoController(CarritoService service) {

        this.service = service;

    }

    @PostMapping
    public CarritoResponse registrar(@RequestBody CarritoRequest request) {

        CarritoEntity entity =
                CarritoEntity.builder()
                        .idCliente(
                                request.idCliente()
                        )
                        .build();

        CarritoEntity guardado = service.registrar(entity);

        return new CarritoResponse(
                guardado.getIdCarrito(),
                guardado.getIdCliente(),
                guardado.getFechaCreacion(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<CarritoResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new CarritoResponse(
                                entity.getIdCarrito(),
                                entity.getIdCliente(),
                                entity.getFechaCreacion(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public CarritoResponse buscarPorId(@PathVariable Long id) {

        CarritoEntity entity =service.buscarPorId(id);

        return new CarritoResponse(
                entity.getIdCarrito(),
                entity.getIdCliente(),
                entity.getFechaCreacion(),
                entity.getEstado()
        );

    }

    @PutMapping("/{id}")
    public CarritoResponse actualizar(
            @PathVariable Long id,
            @RequestBody CarritoRequest request) {

        CarritoEntity entity =
                CarritoEntity.builder()
                        .idCliente(
                                request.idCliente()
                        )
                        .build();

        CarritoEntity actualizado =
                service.actualizar(id, entity);

        return new CarritoResponse(
                actualizado.getIdCarrito(),
                actualizado.getIdCliente(),
                actualizado.getFechaCreacion(),
                actualizado.getEstado()
        );

    }

    @PatchMapping("/{id}/activar")
    public void activar(@PathVariable Long id) {
        service.activar(id);
    }

    @PatchMapping("/{id}/desactivar")
    public void desactivar(@PathVariable Long id) {
        service.desactivar(id);

    }

}