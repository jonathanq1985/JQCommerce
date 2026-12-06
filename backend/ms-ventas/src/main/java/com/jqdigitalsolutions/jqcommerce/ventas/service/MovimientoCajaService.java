package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.MovimientoCajaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.MovimientoCajaRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class MovimientoCajaService {

    private final MovimientoCajaRepository repository;

    public MovimientoCajaService(
            MovimientoCajaRepository repository) {

        this.repository = repository;

    }

    public MovimientoCajaEntity registrar(
            MovimientoCajaEntity entity) {

        return repository.save(entity);

    }

    public List<MovimientoCajaEntity> listar() {

        return repository.findAll();

    }

    public MovimientoCajaEntity buscarPorId(
            Long idMovimientoCaja) {

        return repository.findById(idMovimientoCaja)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Movimiento de caja no encontrado"
                        ));

    }

    public MovimientoCajaEntity actualizar(
            Long idMovimientoCaja,   MovimientoCajaEntity actualizado) {

        MovimientoCajaEntity entity = buscarPorId(idMovimientoCaja);
        entity.setTipoMovimiento(actualizado.getTipoMovimiento());
        entity.setMonto(actualizado.getMonto());
        entity.setDescripcion(actualizado.getDescripcion());
        return repository.save(entity);

    }

    /**
     * Registra un movimiento de egreso
     * en la tabla movimiento_caja.
     *
     * @param idCaja caja afectada
     * @param monto monto del gasto
     * @param descripcion descripción del gasto
     * @return movimiento registrado
     */
    public MovimientoCajaEntity registrarEgreso(
            Long idCaja,
            BigDecimal monto,
            String descripcion) {

        MovimientoCajaEntity movimiento =
                MovimientoCajaEntity.builder()
                        .idCaja(idCaja)
                        .tipoMovimiento("EGRESO")
                        .monto(monto)
                        .descripcion(descripcion)
                        .build();

        return repository.save(movimiento);

    }

}