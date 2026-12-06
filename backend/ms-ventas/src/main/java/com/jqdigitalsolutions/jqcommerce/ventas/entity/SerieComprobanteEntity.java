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

import java.time.LocalDateTime;

@Entity
@Table(name = "serie_comprobante", schema = "ventas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SerieComprobanteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_serie_comprobante")
    private Long idSerieComprobante;

    @Column(name = "id_tipo_comprobante")
    private Long idTipoComprobante;

    private String serie;

    @Column(name = "correlativo_actual")
    private Long correlativoActual;

    private Boolean estado;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @PrePersist
    public void prePersist() {

        this.fechaCreacion = LocalDateTime.now();

        if (this.estado == null) {
            this.estado = true;
        }

        if (this.correlativoActual == null) {
            this.correlativoActual = 0L;
        }

    }

}