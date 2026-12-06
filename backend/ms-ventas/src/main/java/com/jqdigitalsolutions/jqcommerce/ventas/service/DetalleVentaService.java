package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.DetalleVentaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.DetalleVentaRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleVentaService {

    private final DetalleVentaRepository repository;

    public DetalleVentaService(DetalleVentaRepository repository) {

        this.repository = repository;

    }

    public DetalleVentaEntity registrar(DetalleVentaEntity detalle) {
        return repository.save(detalle);

    }

    public List<DetalleVentaEntity> listar() {

        return repository.findAll();

    }

    public DetalleVentaEntity buscarPorId(
            Long idDetalle) {

        return repository.findById(idDetalle)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Detalle de venta no encontrado"
                        ));

    }

}