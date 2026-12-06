CREATE TABLE ventas.serie_comprobante
(
    id_serie_comprobante BIGSERIAL PRIMARY KEY,

    id_tipo_comprobante BIGINT NOT NULL,

    serie VARCHAR(10) NOT NULL,

    correlativo_actual BIGINT NOT NULL DEFAULT 0,

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL
                                       DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_serie_tipo_comprobante
        FOREIGN KEY (id_tipo_comprobante)
            REFERENCES ventas.tipo_comprobante(id_tipo_comprobante)
);