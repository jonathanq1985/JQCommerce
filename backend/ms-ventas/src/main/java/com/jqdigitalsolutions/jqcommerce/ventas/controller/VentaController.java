package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.VentaRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.VentaResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.VentaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.VentaService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ventas")
public class VentaController {

    private final VentaService service;

    public VentaController(
            VentaService service) {

        this.service = service;

    }

    @PostMapping
    public VentaResponse registrar(
            @RequestBody VentaRequest request) {

        VentaEntity entity =
                VentaEntity.builder()
                        .idEmpresa(request.idEmpresa())
                        .idCliente(request.idCliente())
                        .subtotal(request.subtotal())
                        .descuento(request.descuento())
                        .impuesto(request.impuesto())
                        .total(request.total())
                        .estado(request.estado())
                        .build();

        VentaEntity guardada =
                service.registrar(entity);

        return new VentaResponse(
                guardada.getIdVenta(),
                guardada.getIdEmpresa(),
                guardada.getIdCliente(),
                guardada.getFechaVenta(),
                guardada.getSubtotal(),
                guardada.getDescuento(),
                guardada.getImpuesto(),
                guardada.getTotal(),
                guardada.getEstado(),
                guardada.getEstadoRegistro()
        );

    }

    @GetMapping
    public List<VentaResponse> listar() {

        return service.listar()
                .stream()
                .map(venta ->
                        new VentaResponse(
                                venta.getIdVenta(),
                                venta.getIdEmpresa(),
                                venta.getIdCliente(),
                                venta.getFechaVenta(),
                                venta.getSubtotal(),
                                venta.getDescuento(),
                                venta.getImpuesto(),
                                venta.getTotal(),
                                venta.getEstado(),
                                venta.getEstadoRegistro()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public VentaResponse buscarPorId(
            @PathVariable Long id) {

        VentaEntity venta =
                service.buscarPorId(id);

        return new VentaResponse(
                venta.getIdVenta(),
                venta.getIdEmpresa(),
                venta.getIdCliente(),
                venta.getFechaVenta(),
                venta.getSubtotal(),
                venta.getDescuento(),
                venta.getImpuesto(),
                venta.getTotal(),
                venta.getEstado(),
                venta.getEstadoRegistro()
        );

    }

}