package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record VentaMetodoPagoResponse(

        Long idVentaMetodoPago,

        Long idVenta,

        Long idMetodoPago,

        BigDecimal monto

) {
}