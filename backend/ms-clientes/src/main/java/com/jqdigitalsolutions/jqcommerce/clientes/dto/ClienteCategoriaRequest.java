package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.time.LocalDate;

public record ClienteCategoriaRequest(

        Long idCliente,

        Long idCategoria,

        LocalDate fechaInicio,

        LocalDate fechaFin

) {
}