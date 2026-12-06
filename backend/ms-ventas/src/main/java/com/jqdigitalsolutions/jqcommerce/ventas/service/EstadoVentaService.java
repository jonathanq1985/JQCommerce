package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.EstadoVentaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.EstadoVentaRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstadoVentaService {

    private final EstadoVentaRepository repository;

    public EstadoVentaService(
            EstadoVentaRepository repository) {

        this.repository = repository;

    }

    public EstadoVentaEntity registrar(
            EstadoVentaEntity entity) {

        return repository.save(entity);

    }

    public List<EstadoVentaEntity> listar() {

        return repository.findAll();

    }

    public EstadoVentaEntity buscarPorId(
            Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Estado de venta no encontrado"
                        ));

    }

    public EstadoVentaEntity actualizar(
            Long idEstadoVenta,
            EstadoVentaEntity estadoActualizado) {

        EstadoVentaEntity estado =
                buscarPorId(idEstadoVenta);

        estado.setCodigo(
                estadoActualizado.getCodigo()
        );

        estado.setNombre(
                estadoActualizado.getNombre()
        );

        estado.setDescripcion(
                estadoActualizado.getDescripcion()
        );

        return repository.save(estado);

    }

    public void activar(
            Long idEstadoVenta) {

        EstadoVentaEntity estado =
                buscarPorId(idEstadoVenta);

        estado.setEstado(true);

        repository.save(estado);

    }

    public void desactivar(
            Long idEstadoVenta) {

        EstadoVentaEntity estado =
                buscarPorId(idEstadoVenta);

        estado.setEstado(false);

        repository.save(estado);

    }

}