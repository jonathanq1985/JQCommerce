package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto;

public record ProductoStockResponse(

        Long idStock,

        Long idEmpresa,

        Long productoId,

        Integer stockActual,

        Integer stockMinimo,

        Integer stockMaximo,

        Boolean estado

) {
}