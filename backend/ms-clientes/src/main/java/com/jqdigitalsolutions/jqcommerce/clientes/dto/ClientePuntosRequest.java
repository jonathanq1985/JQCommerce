package com.jqdigitalsolutions.jqcommerce.clientes.dto;

public record ClientePuntosRequest(

        Long idCliente,

        Integer puntosAcumulados,

        Integer puntosCanjeados,

        Integer saldoPuntos

) {
}