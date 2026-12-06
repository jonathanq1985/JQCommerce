package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CampaniaResponse(

        Long idCampania,

        String codigo,

        String nombre,

        String descripcion,

        LocalDate fechaInicio,

        LocalDate fechaFin,

        BigDecimal porcentajeDescuento,

        Boolean estado

) {
}