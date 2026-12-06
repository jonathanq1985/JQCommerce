package com.jqdigitalsolutions.jqcommerce.clientes.entity;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cupon", schema = "clientes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CuponEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cupon")
    private Long idCupon;

    private String codigo;

    private String descripcion;

    @Column(name = "porcentaje_descuento")
    private BigDecimal porcentajeDescuento;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "cantidad_maxima")
    private Integer cantidadMaxima;

    @Column(name = "cantidad_utilizada")
    private Integer cantidadUtilizada;

    private Boolean estado;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @PrePersist
    public void prePersist() {

        fechaCreacion = LocalDateTime.now();

        if (estado == null) {
            estado = true;
        }

        if (cantidadUtilizada == null) {
            cantidadUtilizada = 0;
        }

    }

}