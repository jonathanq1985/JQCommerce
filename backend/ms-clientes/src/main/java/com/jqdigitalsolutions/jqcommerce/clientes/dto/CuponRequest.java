package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CuponRequest(

        String codigo,

        String descripcion,

        BigDecimal porcentajeDescuento,

        LocalDate fechaInicio,

        LocalDate fechaFin,

        Integer cantidadMaxima

) {
}