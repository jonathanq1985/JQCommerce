package com.jqdigitalsolutions.jqcommerce.productos.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa el stock disponible
 * de un producto.
 */
@Data
@Builder
@NoArgsConstructor
        @AllArgsConstructor
    public class ProductoStock {

    private Long idStock;

    private Long idEmpresa;

    private Long productoId;

   private Integer stockActual;

   private Integer stockMinimo;

    private Integer stockMaximo;

    private Boolean estado;

}