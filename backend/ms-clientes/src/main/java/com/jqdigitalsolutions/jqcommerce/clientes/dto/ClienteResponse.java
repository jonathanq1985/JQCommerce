package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.time.LocalDate;

public record ClienteResponse(

        Long idCliente,

        Long idEmpresa,

        String tipoDocumento,

        String numeroDocumento,

        String nombres,

        String apellidos,

        String correo,

        String telefono,

        LocalDate fechaNacimiento,

        Boolean estado

) {
}