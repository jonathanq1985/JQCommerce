package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MovimientoCajaResponse(

        Long idMovimientoCaja,

        Long idCaja,

        String tipoMovimiento,

        BigDecimal monto,

        String descripcion,

        LocalDateTime fechaMovimiento

) {
}