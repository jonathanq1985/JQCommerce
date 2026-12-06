package com.jqdigitalsolutions.jqcommerce.clientes.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "categoria_cliente", schema = "clientes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Long idCategoria;

    private String codigo;

    private String nombre;

    private String descripcion;

    @Column(name = "porcentaje_descuento")
    private BigDecimal porcentajeDescuento;

    private Boolean estado;

    @Column(
            name = "fecha_creacion",
            nullable = false,
            updatable = false
    )
    private LocalDateTime fechaCreacion;

    @PrePersist
    public void prePersist() {

        fechaCreacion = LocalDateTime.now();

        if (estado == null) {
            estado = true;
        }

    }

}
