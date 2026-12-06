package com.jqdigitalsolutions.jqcommerce.ventas.dto;

public record MotivoNotaCreditoResponse(

        Long idMotivoNotaCredito,

        String codigo,

        String nombre,

        String descripcion,

        Boolean estado

) {
}