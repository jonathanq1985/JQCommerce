package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record CajaRequest(

        Long idEmpresa,

        BigDecimal saldoInicial

) {
}