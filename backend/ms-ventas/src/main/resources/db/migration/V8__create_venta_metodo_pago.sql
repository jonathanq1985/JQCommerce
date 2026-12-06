CREATE TABLE ventas.venta_metodo_pago
(
    id_venta_metodo_pago BIGSERIAL PRIMARY KEY,

    id_venta BIGINT NOT NULL,

    id_metodo_pago BIGINT NOT NULL,

    monto NUMERIC(15,2) NOT NULL,

    fecha_creacion TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_vmp_venta
        FOREIGN KEY (id_venta)
            REFERENCES ventas.venta(id_venta),

    CONSTRAINT fk_vmp_metodo_pago
        FOREIGN KEY (id_metodo_pago)
            REFERENCES ventas.metodo_pago(id_metodo_pago)
);