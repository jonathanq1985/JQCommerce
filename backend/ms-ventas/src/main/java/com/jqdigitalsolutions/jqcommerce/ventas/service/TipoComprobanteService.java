package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.TipoComprobanteEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.TipoComprobanteRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoComprobanteService {

    private final TipoComprobanteRepository repository;

    public TipoComprobanteService(
            TipoComprobanteRepository repository) {

        this.repository = repository;

    }

    public TipoComprobanteEntity registrar(
            TipoComprobanteEntity entity) {

        return repository.save(entity);

    }

    public List<TipoComprobanteEntity> listar() {

        return repository.findAll();

    }

    public TipoComprobanteEntity buscarPorId(
            Long idTipoComprobante) {

        return repository.findById(idTipoComprobante)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Tipo comprobante no encontrado"
                        ));

    }

}