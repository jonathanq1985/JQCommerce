package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record NotaCreditoRequest(

        Long idComprobanteVenta,

        Long idMotivoNotaCredito,

        BigDecimal monto,

        String observacion

) {
}