package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record DetalleCarritoRequest(

        Long idCarrito,

        Long idProducto,

        BigDecimal cantidad,

        BigDecimal precioUnitario,

        BigDecimal subtotal

) {
}