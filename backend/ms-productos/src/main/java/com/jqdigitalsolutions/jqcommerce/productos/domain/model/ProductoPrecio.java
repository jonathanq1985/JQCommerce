package com.jqdigitalsolutions.jqcommerce.productos.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoPrecio {

    private Long idPrecio;

    private Long productoId;

    private Double precio;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    private Boolean estado;

}