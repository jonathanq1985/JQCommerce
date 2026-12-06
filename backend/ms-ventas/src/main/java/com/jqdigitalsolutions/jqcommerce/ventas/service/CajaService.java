package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.CajaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.CajaRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CajaService {

    private final CajaRepository repository;

    public CajaService(CajaRepository repository) {
        this.repository = repository;
    }

    public CajaEntity registrar(CajaEntity entity) {

        return repository.save(entity);

    }

    public List<CajaEntity> listar() {

        return repository.findAll();

    }

    public CajaEntity buscarPorId(Long idCaja) {

        return repository.findById(idCaja)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Caja no encontrada"
                        ));

    }

    public CajaEntity actualizar(Long idCaja, CajaEntity actualizada) {

        CajaEntity caja = buscarPorId(idCaja);
        caja.setSaldoInicial(actualizada.getSaldoInicial());
        caja.setSaldoFinal(actualizada.getSaldoFinal());
        return repository.save(caja);

    }

    public void cerrarCaja(Long idCaja) {

        CajaEntity caja = buscarPorId(idCaja);

        caja.setEstado(false);
        caja.setFechaCierre(LocalDateTime.now());
        repository.save(caja);

    }
    /**
     * Actualiza el saldo de la caja cuando
     * se registra un egreso.
     *
     * @param idCaja caja afectada
     * @param monto monto del egreso
     */
    public void registrarEgresoCaja(Long idCaja, BigDecimal monto) {

        CajaEntity caja = repository.findById(idCaja)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Caja no encontrada"
                                ));
        BigDecimal saldoActual =
                caja.getSaldoFinal() != null
                        ? caja.getSaldoFinal()
                        : caja.getSaldoInicial();

        BigDecimal nuevoSaldo = saldoActual.subtract(monto);
        caja.setSaldoFinal(nuevoSaldo);
        repository.save(caja);

    }
    /**
     * Abre una nueva caja para iniciar
     * las operaciones del día.
     *
     * @param idCaja identificador de la caja
     */
    public void abrirCaja(Long idCaja) {

        CajaEntity caja = buscarPorId(idCaja);
        caja.setEstado(true);
        caja.setFechaApertura(java.time.LocalDateTime.now());
        repository.save(caja);

    }
    /**
     * Cierra la caja registrando el saldo
     * contado físicamente al final del día.
     *
     * @param idCaja identificador de la caja
     * @param saldoCierre monto contado físicamente
     */
    public void cerrarCaja(Long idCaja, BigDecimal saldoCierre) {

        CajaEntity caja = buscarPorId(idCaja);
        caja.setSaldoCierre(saldoCierre);
        caja.setFechaCierre(java.time.LocalDateTime.now());
        caja.setEstado(false);
        repository.save(caja);

    }

}