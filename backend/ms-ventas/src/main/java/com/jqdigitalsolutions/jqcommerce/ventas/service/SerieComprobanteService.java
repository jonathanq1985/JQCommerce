package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.SerieComprobanteEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.SerieComprobanteRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SerieComprobanteService {

    private final SerieComprobanteRepository repository;

    public SerieComprobanteService(SerieComprobanteRepository repository) {

        this.repository = repository;

    }

    public SerieComprobanteEntity registrar(SerieComprobanteEntity entity) {

        return repository.save(entity);

    }

    public List<SerieComprobanteEntity> listar() {

        return repository.findAll();

    }

    public SerieComprobanteEntity buscarPorId(
            Long idSerieComprobante) {

        return repository.findById(idSerieComprobante)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Serie comprobante no encontrada"
                        ));

    }

}