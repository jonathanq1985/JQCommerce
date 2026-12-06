package com.jqdigitalsolutions.jqcommerce.ventas.dto;

import java.time.LocalDateTime;

public record CarritoResponse(

        Long idCarrito,

        Long idCliente,

        LocalDateTime fechaCreacion,

        Boolean estado

) {
}
