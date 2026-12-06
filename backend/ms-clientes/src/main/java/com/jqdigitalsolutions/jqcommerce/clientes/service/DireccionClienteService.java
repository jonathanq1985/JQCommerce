package com.jqdigitalsolutions.jqcommerce.clientes.service;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.DireccionClienteEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.repository.DireccionClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DireccionClienteService {

    private final DireccionClienteRepository repository;

    public DireccionClienteService(
            DireccionClienteRepository repository) {

        this.repository = repository;

    }

    public DireccionClienteEntity registrar(
            DireccionClienteEntity entity) {

        return repository.save(entity);

    }

    public List<DireccionClienteEntity> listar() {

        return repository.findAll();

    }

    public DireccionClienteEntity buscarPorId(
            Long idDireccion) {

        return repository.findById(idDireccion)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Direccion no encontrada"
                        ));

    }
    public DireccionClienteEntity actualizar(
            Long idDireccion,
            DireccionClienteEntity direccionActualizada) {

        DireccionClienteEntity direccion =
                buscarPorId(idDireccion);

        direccion.setIdCliente(
                direccionActualizada.getIdCliente()
        );

        direccion.setDepartamento(
                direccionActualizada.getDepartamento()
        );

        direccion.setProvincia(
                direccionActualizada.getProvincia()
        );

        direccion.setDistrito(
                direccionActualizada.getDistrito()
        );

        direccion.setDireccion(
                direccionActualizada.getDireccion()
        );

        direccion.setReferencia(
                direccionActualizada.getReferencia()
        );

        direccion.setPrincipal(
                direccionActualizada.getPrincipal()
        );

        return repository.save(direccion);

    }
    public void activar(Long idDireccion) {

        DireccionClienteEntity direccion =
                buscarPorId(idDireccion);

        direccion.setEstado(true);

        repository.save(direccion);

    }
    public void desactivar(Long idDireccion) {

        DireccionClienteEntity direccion =
                buscarPorId(idDireccion);

        direccion.setEstado(false);

        repository.save(direccion);

    }




}