CREATE TABLE ventas.detalle_carrito
(
    id_detalle_carrito BIGSERIAL PRIMARY KEY,

    id_carrito BIGINT NOT NULL,

    id_producto BIGINT NOT NULL,

    cantidad NUMERIC(15,2) NOT NULL,

    precio_unitario NUMERIC(15,2) NOT NULL,

    subtotal NUMERIC(15,2) NOT NULL,

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_detalle_carrito
        FOREIGN KEY (id_carrito)
            REFERENCES ventas.carrito(id_carrito)
);