package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record EgresoCajaRequest(

        Long idCaja,

        BigDecimal monto,

        String descripcion

) {
}