package com.jqdigitalsolutions.jqcommerce.clientes.service;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.CampaniaClienteEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.repository.CampaniaClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampaniaClienteService {

    private final CampaniaClienteRepository repository;

    public CampaniaClienteService(
            CampaniaClienteRepository repository) {

        this.repository = repository;

    }

    public CampaniaClienteEntity registrar(
            CampaniaClienteEntity entity) {

        return repository.save(entity);

    }

    public List<CampaniaClienteEntity> listar() {

        return repository.findAll();

    }

    public CampaniaClienteEntity buscarPorId(
            Long idCampaniaCliente) {

        return repository.findById(idCampaniaCliente)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Campania cliente no encontrada"
                        ));

    }

}