package com.jqdigitalsolutions.jqcommerce.ventas.dto;

public record ComprobanteVentaRequest(

        Long idVenta,

        Long idTipoComprobante,

        Long idSerieComprobante,

        Long numero

) {
}