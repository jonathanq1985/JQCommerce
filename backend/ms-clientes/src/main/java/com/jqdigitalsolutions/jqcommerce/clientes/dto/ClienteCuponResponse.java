package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.time.LocalDateTime;

public record ClienteCuponResponse(

        Long idClienteCupon,

        Long idCliente,

        Long idCupon,

        LocalDateTime fechaAsignacion,

        LocalDateTime fechaUso,

        Boolean utilizado,

        Boolean estado

) {
}