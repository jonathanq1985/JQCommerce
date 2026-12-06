package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.NotaCreditoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.NotaCreditoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotaCreditoService {

    private final NotaCreditoRepository repository;

    public NotaCreditoService(
            NotaCreditoRepository repository) {

        this.repository = repository;

    }

    public NotaCreditoEntity registrar(
            NotaCreditoEntity entity) {

        return repository.save(entity);

    }

    public List<NotaCreditoEntity> listar() {

        return repository.findAll();

    }

    public NotaCreditoEntity buscarPorId(
            Long idNotaCredito) {

        return repository.findById(idNotaCredito)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Nota de credito no encontrada"
                        ));

    }
    public NotaCreditoEntity actualizar(Long idNotaCredito, NotaCreditoEntity notaActualizada) {

        NotaCreditoEntity nota =buscarPorId(idNotaCredito);

        nota.setIdComprobanteVenta(
                notaActualizada.getIdComprobanteVenta()
        );

        nota.setIdMotivoNotaCredito(
                notaActualizada.getIdMotivoNotaCredito()
        );

        nota.setMonto(
                notaActualizada.getMonto()
        );

        nota.setObservacion(
                notaActualizada.getObservacion()
        );

        return repository.save(nota);

    }
    public void activar(Long idNotaCredito) {

        NotaCreditoEntity nota = buscarPorId(idNotaCredito);

        nota.setEstado(true);

        repository.save(nota);

    }
    public void desactivar(Long idNotaCredito) {

        NotaCreditoEntity nota = buscarPorId(idNotaCredito);

        nota.setEstado(false);

        repository.save(nota);

    }

}