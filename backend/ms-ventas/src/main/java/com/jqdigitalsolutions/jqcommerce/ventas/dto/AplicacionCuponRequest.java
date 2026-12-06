package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;

public record AplicacionCuponRequest(

        Long idCarrito,

        Long idClienteCupon,

        BigDecimal porcentajeDescuento,

        BigDecimal montoDescuento

) {
}