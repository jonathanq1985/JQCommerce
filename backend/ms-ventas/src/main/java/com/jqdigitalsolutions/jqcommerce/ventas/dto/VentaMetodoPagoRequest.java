package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record VentaMetodoPagoRequest(

        Long idVenta,

        Long idMetodoPago,

        BigDecimal monto

) {
}
