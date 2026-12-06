package com.jqdigitalsolutions.jqcommerce.clientes.dto;

public record ContactoClienteRequest(

        Long idCliente,

        String nombres,

        String apellidos,

        String cargo,

        String correo,

        String telefono,

        Boolean principal

) {
}