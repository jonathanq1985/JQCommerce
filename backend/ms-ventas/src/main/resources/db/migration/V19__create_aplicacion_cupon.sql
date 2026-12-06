CREATE TABLE ventas.aplicacion_cupon
(
    id_aplicacion_cupon BIGSERIAL PRIMARY KEY,

    id_carrito BIGINT NOT NULL,

    id_cliente_cupon BIGINT NOT NULL,

    porcentaje_descuento NUMERIC(5,2) NOT NULL,

    monto_descuento NUMERIC(15,2) NOT NULL,

    fecha_aplicacion TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP,

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    CONSTRAINT fk_aplicacion_carrito
        FOREIGN KEY (id_carrito)
            REFERENCES ventas.carrito(id_carrito)
);