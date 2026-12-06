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
@Table(name = "venta", schema = "ventas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VentaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta")
    private Long idVenta;

    @Column(name = "id_empresa")
    private Long idEmpresa;

    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(name = "fecha_venta")
    private LocalDateTime fechaVenta;

    private BigDecimal subtotal;

    private BigDecimal descuento;

    private BigDecimal impuesto;

    private BigDecimal total;

    private String estado;

    @Column(name = "estado_registro")
    private Boolean estadoRegistro;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @PrePersist
    public void prePersist() {

        this.fechaVenta = LocalDateTime.now();
        this.fechaCreacion = LocalDateTime.now();

        if (this.estadoRegistro == null) {
            this.estadoRegistro = true;
        }

    }

}