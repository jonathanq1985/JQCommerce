package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record NotaCreditoResponse(

        Long idNotaCredito,

        Long idComprobanteVenta,

        Long idMotivoNotaCredito,

        LocalDateTime fechaEmision,

        BigDecimal monto,

        String observacion,

        Boolean estado

) {
}