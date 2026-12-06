package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record AplicacionPuntosRequest(

        Long idCarrito,

        Long idClientePuntos,

        Integer puntosCanjeados,

        BigDecimal montoDescuento

) {
}