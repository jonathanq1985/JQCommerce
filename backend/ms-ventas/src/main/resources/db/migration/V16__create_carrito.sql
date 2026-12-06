CREATE TABLE ventas.carrito
(
    id_carrito BIGSERIAL PRIMARY KEY,

    id_cliente BIGINT NOT NULL,

    fecha_creacion TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP,

    estado BOOLEAN NOT NULL DEFAULT TRUE
);