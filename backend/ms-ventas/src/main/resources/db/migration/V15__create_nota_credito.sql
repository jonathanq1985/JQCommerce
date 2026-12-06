CREATE TABLE ventas.nota_credito
(
    id_nota_credito BIGSERIAL PRIMARY KEY,

    id_comprobante_venta BIGINT NOT NULL,

    id_motivo_nota_credito BIGINT NOT NULL,

    fecha_emision TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP,

    monto NUMERIC(15,2) NOT NULL,

    observacion VARCHAR(500),

    estado BOOLEAN NOT NULL DEFAULT TRUE,

    fecha_creacion TIMESTAMP NOT NULL
                            DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_nc_comprobante
        FOREIGN KEY (id_comprobante_venta)
            REFERENCES ventas.comprobante_venta(id_comprobante_venta),

    CONSTRAINT fk_nc_motivo
        FOREIGN KEY (id_motivo_nota_credito)
            REFERENCES ventas.motivo_nota_credito(id_motivo_nota_credito)
);