package com.jqdigitalsolutions.jqcommerce.productos.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa un producto del catálogo comercial.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    private Long idProducto;

    private Long categoriaId;

    private Long unidadId;

    private String codigo;

    private String nombre;

    private String descripcion;

    private Double precioVenta;

    private Integer stockMinimo;

    private Boolean estado;

}