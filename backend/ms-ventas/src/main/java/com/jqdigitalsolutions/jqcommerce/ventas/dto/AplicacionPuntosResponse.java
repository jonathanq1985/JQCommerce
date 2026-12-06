package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AplicacionPuntosResponse(

        Long idAplicacionPuntos,

        Long idCarrito,

        Long idClientePuntos,

        Integer puntosCanjeados,

        BigDecimal montoDescuento,

        LocalDateTime fechaAplicacion,

        Boolean estado

) {
}