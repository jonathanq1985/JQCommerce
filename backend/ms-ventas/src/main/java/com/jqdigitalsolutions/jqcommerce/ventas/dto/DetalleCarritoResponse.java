package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record DetalleCarritoResponse(

        Long idDetalleCarrito,

        Long idCarrito,

        Long idProducto,

        BigDecimal cantidad,

        BigDecimal precioUnitario,

        BigDecimal subtotal,

        Boolean estado

) {
}