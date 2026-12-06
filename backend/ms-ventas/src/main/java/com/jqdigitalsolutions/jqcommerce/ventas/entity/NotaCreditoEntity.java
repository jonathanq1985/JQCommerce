package com.jqdigitalsolutions.jqcommerce.ventas.entity;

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

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "nota_credito", schema = "ventas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotaCreditoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_nota_credito")
    private Long idNotaCredito;

    @Column(name = "id_comprobante_venta")
    private Long idComprobanteVenta;

    @Column(name = "id_motivo_nota_credito")
    private Long idMotivoNotaCredito;

    @Column(name = "fecha_emision")
    private LocalDateTime fechaEmision;

    private BigDecimal monto;

    private String observacion;

    private Boolean estado;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @PrePersist
    public void prePersist() {

        this.fechaEmision = LocalDateTime.now();
        this.fechaCreacion = LocalDateTime.now();

        if (this.estado == null) {
            this.estado = true;
        }

    }

}