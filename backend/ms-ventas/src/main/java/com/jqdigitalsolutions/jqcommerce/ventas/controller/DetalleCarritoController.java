package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.DetalleCarritoRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.DetalleCarritoResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.DetalleCarritoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.DetalleCarritoService;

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
@RequestMapping("/api/v1/detalles-carrito")
public class DetalleCarritoController {

    private final DetalleCarritoService service;

    public DetalleCarritoController(
            DetalleCarritoService service) {

        this.service = service;

    }

    @PostMapping
    public DetalleCarritoResponse registrar(
            @RequestBody DetalleCarritoRequest request) {

        DetalleCarritoEntity entity =
                DetalleCarritoEntity.builder()
                        .idCarrito(request.idCarrito())
                        .idProducto(request.idProducto())
                        .cantidad(request.cantidad())
                        .precioUnitario(request.precioUnitario())
                        .subtotal(request.subtotal())
                        .build();

        DetalleCarritoEntity guardado =
                service.registrar(entity);

        return new DetalleCarritoResponse(
                guardado.getIdDetalleCarrito(),
                guardado.getIdCarrito(),
                guardado.getIdProducto(),
                guardado.getCantidad(),
                guardado.getPrecioUnitario(),
                guardado.getSubtotal(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<DetalleCarritoResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new DetalleCarritoResponse(
                                entity.getIdDetalleCarrito(),
                                entity.getIdCarrito(),
                                entity.getIdProducto(),
                                entity.getCantidad(),
                                entity.getPrecioUnitario(),
                                entity.getSubtotal(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public DetalleCarritoResponse buscarPorId(
            @PathVariable Long id) {

        DetalleCarritoEntity entity =
                service.buscarPorId(id);

        return new DetalleCarritoResponse(
                entity.getIdDetalleCarrito(),
                entity.getIdCarrito(),
                entity.getIdProducto(),
                entity.getCantidad(),
                entity.getPrecioUnitario(),
                entity.getSubtotal(),
                entity.getEstado()
        );

    }

    @PutMapping("/{id}")
    public DetalleCarritoResponse actualizar(
            @PathVariable Long id,
            @RequestBody DetalleCarritoRequest request) {

        DetalleCarritoEntity entity =
                DetalleCarritoEntity.builder()
                        .idCarrito(request.idCarrito())
                        .idProducto(request.idProducto())
                        .cantidad(request.cantidad())
                        .precioUnitario(request.precioUnitario())
                        .subtotal(request.subtotal())
                        .build();

        DetalleCarritoEntity actualizado =
                service.actualizar(id, entity);

        return new DetalleCarritoResponse(
                actualizado.getIdDetalleCarrito(),
                actualizado.getIdCarrito(),
                actualizado.getIdProducto(),
                actualizado.getCantidad(),
                actualizado.getPrecioUnitario(),
                actualizado.getSubtotal(),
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