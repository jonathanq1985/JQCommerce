package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.time.LocalDateTime;

public record ComprobanteVentaResponse(

        Long idComprobanteVenta,

        Long idVenta,

        Long idTipoComprobante,

        Long idSerieComprobante,

        Long numero,

        LocalDateTime fechaEmision,

        Boolean estado

) {
}