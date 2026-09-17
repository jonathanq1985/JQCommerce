package com.jqdigitalsolutions.jqcommerce.clientes.service;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.ClienteEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(
            ClienteRepository clienteRepository) {

        this.clienteRepository = clienteRepository;

    }

    public ClienteEntity registrar(
            ClienteEntity cliente) {

        return clienteRepository.save(cliente);

    }

    public List<ClienteEntity> listar() {

        return clienteRepository.findAll();

    }

    public ClienteEntity buscarPorId(
            Long idCliente) {

        return clienteRepository
                .findById(idCliente)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cliente no encontrado"
                        ));

    }

}