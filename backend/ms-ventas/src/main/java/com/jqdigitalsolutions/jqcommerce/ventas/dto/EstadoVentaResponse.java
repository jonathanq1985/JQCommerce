package com.jqdigitalsolutions.jqcommerce.ventas.dto;

public record EstadoVentaResponse(

        Long idEstadoVenta,

        String codigo,

        String nombre,

        String descripcion,

        Boolean estado

) {
}