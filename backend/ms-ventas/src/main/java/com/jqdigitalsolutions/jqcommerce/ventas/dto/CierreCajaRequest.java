package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record CierreCajaRequest(

        Long idCaja,

        BigDecimal saldoCierre

) {
}