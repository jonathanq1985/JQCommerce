package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto;

import java.time.LocalDate;

public record ProductoPrecioResponse(
        Long idPrecio,
        Long productoId,
        Double precio,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        Boolean estado
) {
}