package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto;

public record MarcaResponse(

        Long idMarca,

        String codigo,

        String nombre,

        String descripcion,

        Boolean estado

) {
}