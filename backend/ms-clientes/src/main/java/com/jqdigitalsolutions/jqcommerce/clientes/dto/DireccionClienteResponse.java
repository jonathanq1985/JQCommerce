package com.jqdigitalsolutions.jqcommerce.clientes.dto;

public record DireccionClienteResponse(

        Long idDireccion,

        Long idCliente,

        String departamento,

        String provincia,

        String distrito,

        String direccion,

        String referencia,

        Boolean principal,

        Boolean estado

) {
}
