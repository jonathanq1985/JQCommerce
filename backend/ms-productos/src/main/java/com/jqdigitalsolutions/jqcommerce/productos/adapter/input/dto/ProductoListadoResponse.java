package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto;

public record ProductoListadoResponse(

        Long idProducto,

        String categoria,

        String unidad,

        String codigo,

        String nombre,

        Double precioVenta,

        Boolean estado

) {
}