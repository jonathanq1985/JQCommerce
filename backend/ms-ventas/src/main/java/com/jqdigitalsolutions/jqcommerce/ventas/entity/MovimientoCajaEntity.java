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
@Table(name = "movimiento_caja", schema = "ventas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoCajaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_movimiento_caja")
    private Long idMovimientoCaja;

    @Column(name = "id_caja")
    private Long idCaja;

    @Column(name = "tipo_movimiento")
    private String tipoMovimiento;

    private BigDecimal monto;

    private String descripcion;

    @Column(name = "fecha_movimiento")
    private LocalDateTime fechaMovimiento;

    @PrePersist
    public void prePersist() {

        if (this.fechaMovimiento == null) {
            this.fechaMovimiento = LocalDateTime.now();
        }

    }

}