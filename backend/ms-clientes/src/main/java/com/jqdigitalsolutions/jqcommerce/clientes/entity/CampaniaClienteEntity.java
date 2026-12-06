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
@Table(name = "campania_cliente", schema = "clientes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CampaniaClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_campania_cliente")
    private Long idCampaniaCliente;

    @Column(name = "id_campania")
    private Long idCampania;

    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(name = "fecha_asignacion")
    private LocalDateTime fechaAsignacion;

    private Boolean estado;

    @PrePersist
    public void prePersist() {

        this.fechaAsignacion = LocalDateTime.now();

        if (this.estado == null) {
            this.estado = true;
        }

    }

}