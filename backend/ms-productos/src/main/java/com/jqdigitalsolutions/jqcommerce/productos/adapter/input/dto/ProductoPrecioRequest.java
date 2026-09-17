package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto;

import java.time.LocalDate;

public record ProductoPrecioRequest(
        Long productoId,
        Double precio,
        LocalDate fechaInicio,
        LocalDate fechaFin
) {
}