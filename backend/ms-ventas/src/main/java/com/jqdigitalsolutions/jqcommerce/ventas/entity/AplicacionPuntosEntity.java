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
@Table(name = "aplicacion_puntos", schema = "ventas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AplicacionPuntosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aplicacion_puntos")
    private Long idAplicacionPuntos;

    @Column(name = "id_carrito")
    private Long idCarrito;

    @Column(name = "id_cliente_puntos")
    private Long idClientePuntos;

    @Column(name = "puntos_canjeados")
    private Integer puntosCanjeados;

    @Column(name = "monto_descuento")
    private BigDecimal montoDescuento;

    @Column(name = "fecha_aplicacion")
    private LocalDateTime fechaAplicacion;

    private Boolean estado;

    @PrePersist
    public void prePersist() {

        this.fechaAplicacion = LocalDateTime.now();

        if (this.estado == null) {
            this.estado = true;
        }

    }

}