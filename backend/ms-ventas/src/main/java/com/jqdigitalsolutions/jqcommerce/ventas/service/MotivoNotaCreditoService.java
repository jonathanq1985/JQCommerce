package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.MotivoNotaCreditoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.MotivoNotaCreditoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MotivoNotaCreditoService {

    private final MotivoNotaCreditoRepository repository;

    public MotivoNotaCreditoService(
            MotivoNotaCreditoRepository repository) {

        this.repository = repository;

    }

    public MotivoNotaCreditoEntity registrar(
            MotivoNotaCreditoEntity entity) {

        return repository.save(entity);

    }

    public List<MotivoNotaCreditoEntity> listar() {

        return repository.findAll();

    }

    public MotivoNotaCreditoEntity buscarPorId(
            Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Motivo de nota credito no encontrado"
                        ));

    }
    public MotivoNotaCreditoEntity actualizar(
            Long idMotivoNotaCredito,
            MotivoNotaCreditoEntity motivoActualizado) {

        MotivoNotaCreditoEntity motivo =
                buscarPorId(idMotivoNotaCredito);

        motivo.setCodigo(
                motivoActualizado.getCodigo()
        );

        motivo.setNombre(
                motivoActualizado.getNombre()
        );

        motivo.setDescripcion(
                motivoActualizado.getDescripcion()
        );

        return repository.save(motivo);

    }
    public void activar(
            Long idMotivoNotaCredito) {

        MotivoNotaCreditoEntity motivo =
                buscarPorId(idMotivoNotaCredito);

        motivo.setEstado(true);

        repository.save(motivo);

    }

    public void desactivar(
            Long idMotivoNotaCredito) {

        MotivoNotaCreditoEntity motivo =
                buscarPorId(idMotivoNotaCredito);

        motivo.setEstado(false);

        repository.save(motivo);

    }
}