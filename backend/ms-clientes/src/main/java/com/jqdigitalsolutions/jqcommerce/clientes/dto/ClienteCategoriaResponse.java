package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.time.LocalDate;

public record ClienteCategoriaResponse(

        Long idClienteCategoria,

        Long idCliente,

        Long idCategoria,

        LocalDate fechaInicio,

        LocalDate fechaFin,

        Boolean estado

) {
}