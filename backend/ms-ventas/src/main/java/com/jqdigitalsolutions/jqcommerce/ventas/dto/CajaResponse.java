package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CajaResponse(

        Long idCaja,

        Long idEmpresa,

        LocalDateTime fechaApertura,

        LocalDateTime fechaCierre,

        BigDecimal saldoInicial,

        BigDecimal saldoFinal,

        Boolean estado

) {
}