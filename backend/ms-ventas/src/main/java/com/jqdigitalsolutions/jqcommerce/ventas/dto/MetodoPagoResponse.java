package com.jqdigitalsolutions.jqcommerce.ventas.dto;

public record MetodoPagoResponse(

        Long idMetodoPago,

        String codigo,

        String nombre,

        String descripcion,

        Boolean estado

) {
}