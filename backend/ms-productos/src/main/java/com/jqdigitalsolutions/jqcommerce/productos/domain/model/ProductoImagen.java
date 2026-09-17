package com.jqdigitalsolutions.jqcommerce.productos.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoImagen {

    private Long idImagen;

    private Long productoId;

    private String nombreArchivo;

    private String rutaArchivo;

    private Boolean imagenPrincipal;

    private Boolean estado;

}
