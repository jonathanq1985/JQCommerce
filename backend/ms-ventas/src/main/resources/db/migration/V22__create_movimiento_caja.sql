CREATE TABLE ventas.movimiento_caja
(
    id_movimiento_caja BIGSERIAL PRIMARY KEY,

    id_caja BIGINT NOT NULL,

    tipo_movimiento VARCHAR(20) NOT NULL,

    monto NUMERIC(15,2) NOT NULL,

    descripcion VARCHAR(500),

    fecha_movimiento TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_movimiento_caja
        FOREIGN KEY (id_caja)
            REFERENCES ventas.caja(id_caja)
);