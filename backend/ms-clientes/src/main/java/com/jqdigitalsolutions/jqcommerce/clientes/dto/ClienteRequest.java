package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.time.LocalDate;

public record ClienteRequest(

        Long idEmpresa,

        String tipoDocumento,

        String numeroDocumento,

        String nombres,

        String apellidos,

        String correo,

        String telefono,

        LocalDate fechaNacimiento

) {
}