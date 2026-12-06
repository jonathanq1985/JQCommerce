INSERT INTO ventas.motivo_nota_credito
(
    codigo,
    nombre,
    descripcion
)
VALUES
    (
        '01',
        'Anulacion de la operacion',
        'Anula completamente la venta'
    ),
    (
        '02',
        'Anulacion por error RUC',
        'Error en datos del cliente'
    ),
    (
        '03',
        'Correccion descripcion',
        'Correccion de descripcion'
    ),
    (
        '07',
        'Devolucion total',
        'Devolucion completa'
    ),
    (
        '08',
        'Devolucion parcial',
        'Devolucion parcial'
    );