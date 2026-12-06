CREATE TABLE ventas.tipo_comprobante
(
    id_tipo_comprobante BIGSERIAL PRIMARY KEY,

    codigo VARCHAR(20) NOT NULL UNIQUE,

    nombre VARCHAR(100) NOT NULL,

    descripcion VARCHAR(300),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP
);