package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record DetalleVentaRequest(

        Long idVenta,

        Long idProducto,

        BigDecimal cantidad,

        BigDecimal precioUnitario,

        BigDecimal subtotal

) {
}