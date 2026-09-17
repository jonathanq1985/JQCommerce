package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto;

public record ProductoStockRequest(

        Long idEmpresa,

        Long productoId,

        Integer stockActual,

        Integer stockMinimo,

        Integer stockMaximo

) {
}