package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto;

public record ProductoImagenResponse(

        Long idImagen,

        Long productoId,

        String nombreArchivo,

        String rutaArchivo,

        Boolean imagenPrincipal,

        Boolean estado

) {
}