package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record VentaRequest(

        Long idEmpresa,

        Long idCliente,

        BigDecimal subtotal,

        BigDecimal descuento,

        BigDecimal impuesto,

        BigDecimal total,

        String estado

) {
}