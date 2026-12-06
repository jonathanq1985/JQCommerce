CREATE TABLE ventas.aplicacion_puntos
(
    id_aplicacion_puntos BIGSERIAL PRIMARY KEY,

    id_carrito BIGINT NOT NULL,

    id_cliente_puntos BIGINT NOT NULL,

    puntos_canjeados INTEGER NOT NULL,

    monto_descuento NUMERIC(15,2) NOT NULL,

    fecha_aplicacion TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP,

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    CONSTRAINT fk_aplicacion_puntos_carrito
        FOREIGN KEY (id_carrito)
            REFERENCES ventas.carrito(id_carrito)
);