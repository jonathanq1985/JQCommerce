package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record MovimientoCajaRequest(

        Long idCaja,

        String tipoMovimiento,

        BigDecimal monto,

        String descripcion

) {
}
