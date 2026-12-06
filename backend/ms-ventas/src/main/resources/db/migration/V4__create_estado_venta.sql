CREATE TABLE ventas.estado_venta
(
    id_estado_venta BIGSERIAL PRIMARY KEY,

    codigo VARCHAR(30) NOT NULL UNIQUE,

    nombre VARCHAR(100) NOT NULL,

    descripcion VARCHAR(300),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP
);