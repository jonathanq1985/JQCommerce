package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CuponResponse(

        Long idCupon,

        String codigo,

        String descripcion,

        BigDecimal porcentajeDescuento,

        LocalDate fechaInicio,

        LocalDate fechaFin,

        Integer cantidadMaxima,

        Integer cantidadUtilizada,

        Boolean estado

) {
}
