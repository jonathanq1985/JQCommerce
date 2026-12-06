package com.jqdigitalsolutions.jqcommerce.ventas.dto;

public record ParametroSistemaResponse(

        Long idParametro,

        Long empresaId,

        String codigo,

        String nombre,

        String valor,

        String descripcion

) {
}