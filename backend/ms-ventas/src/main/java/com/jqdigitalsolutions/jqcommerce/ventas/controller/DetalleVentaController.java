package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.DetalleVentaRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.DetalleVentaResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.DetalleVentaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.DetalleVentaService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/detalles-venta")
public class DetalleVentaController {

    private final DetalleVentaService service;

    public DetalleVentaController(DetalleVentaService service) {

        this.service = service;

    }

    @PostMapping
    public DetalleVentaResponse registrar(@RequestBody DetalleVentaRequest request) {

        DetalleVentaEntity entity =
                DetalleVentaEntity.builder()
                        .idVenta(request.idVenta())
                        .idProducto(request.idProducto())
                        .cantidad(request.cantidad())
                        .precioUnitario(request.precioUnitario())
                        .subtotal(request.subtotal())
                        .build();

        DetalleVentaEntity guardado = service.registrar(entity);

        return new DetalleVentaResponse(
                guardado.getIdDetalle(),
                guardado.getIdVenta(),
                guardado.getIdProducto(),
                guardado.getCantidad(),
                guardado.getPrecioUnitario(),
                guardado.getSubtotal()
        );

    }

    @GetMapping
    public List<DetalleVentaResponse> listar() {

        return service.listar()
                .stream()
                .map(detalle ->
                        new DetalleVentaResponse(
                                detalle.getIdDetalle(),
                                detalle.getIdVenta(),
                                detalle.getIdProducto(),
                                detalle.getCantidad(),
                                detalle.getPrecioUnitario(),
                                detalle.getSubtotal()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public DetalleVentaResponse buscarPorId(@PathVariable Long id) {

        DetalleVentaEntity detalle =
                service.buscarPorId(id);

        return new DetalleVentaResponse(
                detalle.getIdDetalle(),
                detalle.getIdVenta(),
                detalle.getIdProducto(),
                detalle.getCantidad(),
                detalle.getPrecioUnitario(),
                detalle.getSubtotal()
        );

    }

}