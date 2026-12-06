package com.jqdigitalsolutions.jqcommerce.clientes.dto;

import java.math.BigDecimal;

public record CategoriaClienteResponse(

        Long idCategoria,

        String codigo,

        String nombre,

        String descripcion,

        BigDecimal porcentajeDescuento,

        Boolean estado

) {
}