package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.GenerarVentaRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.GenerarVentaResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.VentaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.proceso.GenerarVentaDesdeCarritoService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/procesos-venta")
public class ProcesoVentaController {

    private final GenerarVentaDesdeCarritoService service;

    public ProcesoVentaController(
            GenerarVentaDesdeCarritoService service) {

        this.service = service;

    }

    @PostMapping("/generar")
    public GenerarVentaResponse generar(
            @RequestBody GenerarVentaRequest request) {

        VentaEntity venta =
                service.generarVenta(
                        request.idCarrito(),
                        request.idEmpresa(),
                        request.idCliente(),
                        request.idTipoComprobante(),
                        request.idSerieComprobante(),
                        request.idMetodoPago(),
                        request.idCaja()
                );

        return new GenerarVentaResponse(
                venta.getIdVenta(),
                null,
                "Venta generada correctamente"
        );

    }

}