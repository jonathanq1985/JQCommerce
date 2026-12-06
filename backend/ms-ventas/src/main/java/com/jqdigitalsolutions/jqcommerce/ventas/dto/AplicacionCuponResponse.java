package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AplicacionCuponResponse(

        Long idAplicacionCupon,

        Long idCarrito,

        Long idClienteCupon,

        BigDecimal porcentajeDescuento,

        BigDecimal montoDescuento,

        LocalDateTime fechaAplicacion,

        Boolean estado

) {
}