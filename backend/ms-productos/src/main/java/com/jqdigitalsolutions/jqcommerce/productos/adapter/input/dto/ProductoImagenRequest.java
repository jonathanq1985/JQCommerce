package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto;

public record ProductoImagenRequest(
        Long productoId,
        String nombreArchivo,
        String rutaArchivo,
        Boolean imagenPrincipal
) {
}