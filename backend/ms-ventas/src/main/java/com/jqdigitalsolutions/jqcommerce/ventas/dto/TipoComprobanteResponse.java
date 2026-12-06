package com.jqdigitalsolutions.jqcommerce.ventas.dto;

public record TipoComprobanteResponse(

        Long idTipoComprobante,

        String codigo,

        String nombre,

        String descripcion,

        Boolean estado

) {
}