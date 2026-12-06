package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.math.BigDecimal;

public record CategoriaClienteRequest(

        String codigo,

        String nombre,

        String descripcion,

        BigDecimal porcentajeDescuento

) {
}