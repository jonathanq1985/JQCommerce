package com.jqdigitalsolutions.jqcommerce.clientes.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "campania", schema = "clientes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CampaniaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_campania")
    private Long idCampania;

    private String codigo;

    private String nombre;

    private String descripcion;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "porcentaje_descuento")
    private BigDecimal porcentajeDescuento;

    private Boolean estado;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @PrePersist
    public void prePersist() {

        fechaCreacion = LocalDateTime.now();

        if (estado == null) {
            estado = true;
        }

    }

}