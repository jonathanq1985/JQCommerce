package com.jqdigitalsolutions.jqcommerce.clientes.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "direccion_cliente", schema = "clientes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DireccionClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_direccion")
    private Long idDireccion;

    @Column(name = "id_cliente")
    private Long idCliente;

    private String departamento;

    private String provincia;

    private String distrito;

    private String direccion;

    private String referencia;

    private Boolean principal;

    private Boolean estado;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @PrePersist
    public void prePersist() {

        fechaCreacion = LocalDateTime.now();

        if (estado == null) {
            estado = true;
        }

        if (principal == null) {
            principal = false;
        }

    }

}