package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VentaResponse(

        Long idVenta,

        Long idEmpresa,

        Long idCliente,

        LocalDateTime fechaVenta,

        BigDecimal subtotal,

        BigDecimal descuento,

        BigDecimal impuesto,

        BigDecimal total,

        String estado,

        Boolean estadoRegistro

) {
}