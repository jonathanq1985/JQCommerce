package com.jqdigitalsolutions.jqcommerce.ventas.dto;

public record GenerarVentaRequest(

        Long idCarrito,

        Long idCliente,

        Long idEmpresa,

        Long idTipoComprobante,

        Long idSerieComprobante,

        Long idMetodoPago,
        Long idCaja

) {
}