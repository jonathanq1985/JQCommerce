package com.jqdigitalsolutions.jqcommerce.clientes.dto;

public record ContactoClienteResponse(

        Long idContacto,

        Long idCliente,

        String nombres,

        String apellidos,

        String cargo,

        String correo,

        String telefono,

        Boolean principal,

        Boolean estado

) {
}