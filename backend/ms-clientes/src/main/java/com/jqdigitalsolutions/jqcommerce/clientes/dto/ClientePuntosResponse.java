package com.jqdigitalsolutions.jqcommerce.clientes.dto;

public record ClientePuntosResponse(

        Long idPuntos,

        Long idCliente,

        Integer puntosAcumulados,

        Integer puntosCanjeados,

        Integer saldoPuntos,

        Boolean estado

) {
}