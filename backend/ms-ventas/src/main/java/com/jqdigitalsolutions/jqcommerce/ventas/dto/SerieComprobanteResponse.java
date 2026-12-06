package com.jqdigitalsolutions.jqcommerce.ventas.dto;

public record SerieComprobanteResponse(

        Long idSerieComprobante,

        Long idTipoComprobante,

        String serie,

        Long correlativoActual,

        Boolean estado

) {
}