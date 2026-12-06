package com.jqdigitalsolutions.jqcommerce.clientes.service;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.ClienteCategoriaEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.repository.ClienteCategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteCategoriaService {

    private final ClienteCategoriaRepository repository;

    public ClienteCategoriaService(
            ClienteCategoriaRepository repository) {

        this.repository = repository;

    }

    public ClienteCategoriaEntity registrar(
            ClienteCategoriaEntity entity) {

        return repository.save(entity);

    }

    public List<ClienteCategoriaEntity> listar() {

        return repository.findAll();

    }

    public ClienteCategoriaEntity buscarPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Asignacion no encontrada"
                        ));

    }
    public ClienteCategoriaEntity actualizar(
            Long idClienteCategoria,
            ClienteCategoriaEntity clienteCategoriaActualizada) {

        ClienteCategoriaEntity clienteCategoria =
                buscarPorId(idClienteCategoria);

        clienteCategoria.setIdCliente(
                clienteCategoriaActualizada.getIdCliente()
        );

        clienteCategoria.setIdCategoria(
                clienteCategoriaActualizada.getIdCategoria()
        );

        clienteCategoria.setFechaInicio(
                clienteCategoriaActualizada.getFechaInicio()
        );

        clienteCategoria.setFechaFin(
                clienteCategoriaActualizada.getFechaFin()
        );

        return repository.save(clienteCategoria);

    }
    public void activar(Long idClienteCategoria) {

        ClienteCategoriaEntity clienteCategoria =
                buscarPorId(idClienteCategoria);

        clienteCategoria.setEstado(true);

        repository.save(clienteCategoria);

    }
    public void desactivar(Long idClienteCategoria) {

        ClienteCategoriaEntity clienteCategoria =
                buscarPorId(idClienteCategoria);

        clienteCategoria.setEstado(false);

        repository.save(clienteCategoria);

    }

}