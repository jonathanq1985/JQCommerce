package com.jqdigitalsolutions.jqcommerce.clientes.dto;

public record DireccionClienteRequest(

        Long idCliente,

        String departamento,

        String provincia,

        String distrito,

        String direccion,

        String referencia,

        Boolean principal

) {
}