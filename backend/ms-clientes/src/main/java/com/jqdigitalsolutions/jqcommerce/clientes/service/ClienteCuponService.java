package com.jqdigitalsolutions.jqcommerce.clientes.service;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.ClienteCuponEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.repository.ClienteCuponRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteCuponService {

    private final ClienteCuponRepository repository;

    public ClienteCuponService(
            ClienteCuponRepository repository) {

        this.repository = repository;

    }

    public ClienteCuponEntity registrar(
            ClienteCuponEntity entity) {

        return repository.save(entity);

    }

    public List<ClienteCuponEntity> listar() {

        return repository.findAll();

    }

    public ClienteCuponEntity buscarPorId(
            Long idClienteCupon) {

        return repository.findById(idClienteCupon)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cliente cupon no encontrado"
                        ));

    }

}