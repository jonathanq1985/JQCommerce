package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto;

public record ProductoDetalleResponse(

        Long idProducto,

        Long categoriaId,

        Long unidadId,

        String codigo,

        String nombre,

        String descripcion,

        Double precioVenta,

        Integer stockMinimo,

        Boolean estado

) {
}