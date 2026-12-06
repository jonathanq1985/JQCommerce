package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record DetalleVentaResponse(

        Long idDetalle,

        Long idVenta,

        Long idProducto,

        BigDecimal cantidad,

        BigDecimal precioUnitario,

        BigDecimal subtotal

) {
}