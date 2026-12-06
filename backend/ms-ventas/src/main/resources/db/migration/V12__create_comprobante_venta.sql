CREATE TABLE ventas.comprobante_venta
(
    id_comprobante_venta BIGSERIAL PRIMARY KEY,

    id_venta BIGINT NOT NULL,

    id_tipo_comprobante BIGINT NOT NULL,

    id_serie_comprobante BIGINT NOT NULL,

    numero BIGINT NOT NULL,

    fecha_emision TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP,

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_cv_venta
        FOREIGN KEY (id_venta)
            REFERENCES ventas.venta(id_venta),

    CONSTRAINT fk_cv_tipo
        FOREIGN KEY (id_tipo_comprobante)
            REFERENCES ventas.tipo_comprobante(id_tipo_comprobante),

    CONSTRAINT fk_cv_serie
        FOREIGN KEY (id_serie_comprobante)
            REFERENCES ventas.serie_comprobante(id_serie_comprobante)
);