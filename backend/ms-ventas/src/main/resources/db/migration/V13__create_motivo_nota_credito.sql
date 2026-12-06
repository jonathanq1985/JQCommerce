CREATE TABLE ventas.motivo_nota_credito
(
    id_motivo_nota_credito BIGSERIAL PRIMARY KEY,

    codigo VARCHAR(10) NOT NULL UNIQUE,

    nombre VARCHAR(200) NOT NULL,

    descripcion VARCHAR(500),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP
);