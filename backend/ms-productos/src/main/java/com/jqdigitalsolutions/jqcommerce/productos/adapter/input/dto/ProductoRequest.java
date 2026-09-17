package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto;

public record ProductoRequest(

        Long categoriaId,

        Long unidadId,

        String codigo,

        String nombre,

        String descripcion,

        Double precioVenta,

        Integer stockMinimo

) {
}