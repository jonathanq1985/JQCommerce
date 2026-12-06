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

    public ClienteEntity actualizar(Long idCliente,ClienteEntity clienteActualizado) {

        ClienteEntity cliente =buscarPorId(idCliente);

        cliente.setIdEmpresa(
                clienteActualizado.getIdEmpresa()
        );

        cliente.setTipoDocumento(
                clienteActualizado.getTipoDocumento()
        );

        cliente.setNumeroDocumento(
                clienteActualizado.getNumeroDocumento()
        );

        cliente.setNombres(
                clienteActualizado.getNombres()
        );

        cliente.setApellidos(
                clienteActualizado.getApellidos()
        );

        cliente.setCorreo(
                clienteActualizado.getCorreo()
        );

        cliente.setTelefono(
                clienteActualizado.getTelefono()
        );

        cliente.setFechaNacimiento(
                clienteActualizado.getFechaNacimiento()
        );

        return clienteRepository.save(cliente);

    }
    public void desactivar(Long idCliente) {

        ClienteEntity cliente = buscarPorId(idCliente);
        cliente.setEstado(false);
        clienteRepository.save(cliente);
    }
    public void activar(Long idCliente) {

        ClienteEntity cliente = buscarPorId(idCliente);
        cliente.setEstado(true);
        clienteRepository.save(cliente);
    }




}