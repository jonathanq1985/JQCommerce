package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.time.LocalDateTime;

public record CampaniaClienteResponse(

        Long idCampaniaCliente,

        Long idCampania,

        Long idCliente,

        LocalDateTime fechaAsignacion,

        Boolean estado

) {
}
