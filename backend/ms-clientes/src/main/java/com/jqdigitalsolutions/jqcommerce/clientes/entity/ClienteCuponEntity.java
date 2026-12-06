package com.jqdigitalsolutions.jqcommerce.clientes.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "cliente_cupon", schema = "clientes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteCuponEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente_cupon")
    private Long idClienteCupon;

    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(name = "id_cupon")
    private Long idCupon;

    @Column(name = "fecha_asignacion")
    private LocalDateTime fechaAsignacion;

    @Column(name = "fecha_uso")
    private LocalDateTime fechaUso;

    private Boolean utilizado;

    private Boolean estado;

    @PrePersist
    public void prePersist() {

        this.fechaAsignacion = LocalDateTime.now();

        if (this.utilizado == null) {
            this.utilizado = false;
        }

        if (this.estado == null) {
            this.estado = true;
        }

    }

}