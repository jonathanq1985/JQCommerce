package com.jqdigitalsolutions.jqcommerce.clientes.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cliente_puntos", schema = "clientes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientePuntosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_puntos")
    private Long idPuntos;

    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(name = "puntos_acumulados")
    private Integer puntosAcumulados;

    @Column(name = "puntos_canjeados")
    private Integer puntosCanjeados;

    @Column(name = "saldo_puntos")
    private Integer saldoPuntos;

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