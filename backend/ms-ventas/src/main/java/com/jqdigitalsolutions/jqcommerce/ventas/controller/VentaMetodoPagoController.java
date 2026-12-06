package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.VentaMetodoPagoRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.VentaMetodoPagoResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.VentaMetodoPagoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.VentaMetodoPagoService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ventas-metodos-pago")
public class VentaMetodoPagoController {

    private final VentaMetodoPagoService service;

    public VentaMetodoPagoController(VentaMetodoPagoService service) {
        this.service = service;

    }

    @PostMapping
    public VentaMetodoPagoResponse registrar(@RequestBody VentaMetodoPagoRequest request) {

        VentaMetodoPagoEntity entity = VentaMetodoPagoEntity.builder()
                        .idVenta(request.idVenta())
                        .idMetodoPago(request.idMetodoPago())
                        .monto(request.monto())
                        .build();

        VentaMetodoPagoEntity guardado = service.registrar(entity);

        return new VentaMetodoPagoResponse(
                guardado.getIdVentaMetodoPago(),
                guardado.getIdVenta(),
                guardado.getIdMetodoPago(),
                guardado.getMonto()
        );

    }
    @GetMapping
    public List<VentaMetodoPagoResponse> listar() {

        return service.listar()
                .stream()
                .map(entity -> new VentaMetodoPagoResponse(
                                entity.getIdVentaMetodoPago(),
                                entity.getIdVenta(),
                                entity.getIdMetodoPago(),
                                entity.getMonto()
                        )
                )
                .toList();

    }
    @GetMapping("/{id}")
    public VentaMetodoPagoResponse buscarPorId(
            @PathVariable Long id) {

        VentaMetodoPagoEntity entity =
                service.buscarPorId(id);

        return new VentaMetodoPagoResponse(
                entity.getIdVentaMetodoPago(),
                entity.getIdVenta(),
                entity.getIdMetodoPago(),
                entity.getMonto()
        );

    }
}