CREATE TABLE ventas.caja
(
    id_caja BIGSERIAL PRIMARY KEY,

    id_empresa BIGINT NOT NULL,

    fecha_apertura TIMESTAMP NOT NULL,

    fecha_cierre TIMESTAMP,

    saldo_inicial NUMERIC(15,2) NOT NULL,

    saldo_final NUMERIC(15,2),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP
);