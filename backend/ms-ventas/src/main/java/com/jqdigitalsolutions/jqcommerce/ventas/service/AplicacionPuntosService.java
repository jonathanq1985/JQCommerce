package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.AplicacionPuntosEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.AplicacionPuntosRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AplicacionPuntosService {

    private final AplicacionPuntosRepository repository;

    public AplicacionPuntosService(
            AplicacionPuntosRepository repository) {

        this.repository = repository;

    }

    public AplicacionPuntosEntity registrar(
            AplicacionPuntosEntity entity) {

        return repository.save(entity);

    }

    public List<AplicacionPuntosEntity> listar() {

        return repository.findAll();

    }

    public AplicacionPuntosEntity buscarPorId(
            Long idAplicacionPuntos) {

        return repository.findById(idAplicacionPuntos)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Aplicación de puntos no encontrada"
                        ));

    }
    public AplicacionPuntosEntity actualizar(
            Long idAplicacionPuntos,
            AplicacionPuntosEntity actualizado) {

        AplicacionPuntosEntity entity =
                buscarPorId(idAplicacionPuntos);

        entity.setIdCarrito(
                actualizado.getIdCarrito()
        );

        entity.setIdClientePuntos(
                actualizado.getIdClientePuntos()
        );

        entity.setPuntosCanjeados(
                actualizado.getPuntosCanjeados()
        );

        entity.setMontoDescuento(
                actualizado.getMontoDescuento()
        );

        return repository.save(entity);

    }

    public void activar(
            Long idAplicacionPuntos) {

        AplicacionPuntosEntity entity =
                buscarPorId(idAplicacionPuntos);

        entity.setEstado(true);

        repository.save(entity);

    }

    public void desactivar(
            Long idAplicacionPuntos) {

        AplicacionPuntosEntity entity =
                buscarPorId(idAplicacionPuntos);

        entity.setEstado(false);

        repository.save(entity);

    }



}