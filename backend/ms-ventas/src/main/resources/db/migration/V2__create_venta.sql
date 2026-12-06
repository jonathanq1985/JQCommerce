CREATE TABLE ventas.venta
(
    id_venta BIGSERIAL PRIMARY KEY,

    id_empresa BIGINT NOT NULL,

    id_cliente BIGINT NOT NULL,

    fecha_venta TIMESTAMP NOT NULL
                                     DEFAULT CURRENT_TIMESTAMP,

    subtotal NUMERIC(15,2) NOT NULL,

    descuento NUMERIC(15,2) NOT NULL DEFAULT 0,

    impuesto NUMERIC(15,2) NOT NULL DEFAULT 0,

    total NUMERIC(15,2) NOT NULL,

    estado VARCHAR(20) NOT NULL,

    estado_registro BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL
                                     DEFAULT CURRENT_TIMESTAMP
);