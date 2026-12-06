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
@Table(name = "aplicacion_cupon", schema = "ventas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AplicacionCuponEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aplicacion_cupon")
    private Long idAplicacionCupon;

    @Column(name = "id_carrito")
    private Long idCarrito;

    @Column(name = "id_cliente_cupon")
    private Long idClienteCupon;

    @Column(name = "porcentaje_descuento")
    private BigDecimal porcentajeDescuento;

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