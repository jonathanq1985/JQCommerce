package com.jqdigitalsolutions.jqcommerce.clientes.service;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.ClientePuntosEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.repository.ClientePuntosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientePuntosService {

    private final ClientePuntosRepository repository;

    public ClientePuntosService(
            ClientePuntosRepository repository) {

        this.repository = repository;

    }

    public ClientePuntosEntity registrar(ClientePuntosEntity entity) {

        return repository.save(entity);

    }

    public List<ClientePuntosEntity> listar() {

        return repository.findAll();

    }

    public ClientePuntosEntity buscarPorId(
            Long idPuntos) {

        return repository.findById(idPuntos)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Registro no encontrado"
                        ));

    }
    public ClientePuntosEntity actualizar(
            Long idPuntos,
            ClientePuntosEntity puntosActualizados) {

        ClientePuntosEntity puntos =
                buscarPorId(idPuntos);

        puntos.setIdCliente(
                puntosActualizados.getIdCliente()
        );

        puntos.setPuntosAcumulados(
                puntosActualizados.getPuntosAcumulados()
        );

        puntos.setPuntosCanjeados(
                puntosActualizados.getPuntosCanjeados()
        );

        puntos.setSaldoPuntos(
                puntosActualizados.getSaldoPuntos()
        );

        return repository.save(puntos);

    }
    public void activar(Long idPuntos) {

        ClientePuntosEntity puntos =
                buscarPorId(idPuntos);

        puntos.setEstado(true);

        repository.save(puntos);

    }

    public void desactivar(Long idPuntos) {

        ClientePuntosEntity puntos =
                buscarPorId(idPuntos);

        puntos.setEstado(false);

        repository.save(puntos);

    }



}