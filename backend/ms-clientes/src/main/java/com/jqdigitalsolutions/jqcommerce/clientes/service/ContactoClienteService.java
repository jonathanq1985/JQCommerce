package com.jqdigitalsolutions.jqcommerce.clientes.service;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.ContactoClienteEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.repository.ContactoClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactoClienteService {

    private final ContactoClienteRepository repository;

    public ContactoClienteService(ContactoClienteRepository repository) {
        this.repository = repository;
    }
    public ContactoClienteEntity registrar(ContactoClienteEntity entity) {

        return repository.save(entity);

    }

    public List<ContactoClienteEntity> listar() {

        return repository.findAll();

    }

    public ContactoClienteEntity buscarPorId(
            Long idContacto) {

        return repository.findById(idContacto)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Contacto no encontrado"
                        ));

    }
    public ContactoClienteEntity actualizar(
            Long idContacto,
            ContactoClienteEntity contactoActualizado) {

        ContactoClienteEntity contacto =
                buscarPorId(idContacto);

        contacto.setIdCliente(
                contactoActualizado.getIdCliente()
        );

        contacto.setNombres(
                contactoActualizado.getNombres()
        );

        contacto.setApellidos(
                contactoActualizado.getApellidos()
        );

        contacto.setCargo(
                contactoActualizado.getCargo()
        );

        contacto.setCorreo(
                contactoActualizado.getCorreo()
        );

        contacto.setTelefono(
                contactoActualizado.getTelefono()
        );

        contacto.setPrincipal(
                contactoActualizado.getPrincipal()
        );

        return repository.save(contacto);

    }
    public void activar(Long idContacto) {

        ContactoClienteEntity contacto =
                buscarPorId(idContacto);

        contacto.setEstado(true);

        repository.save(contacto);

    }
    public void desactivar(Long idContacto) {

        ContactoClienteEntity contacto =
                buscarPorId(idContacto);

        contacto.setEstado(false);

        repository.save(contacto);

    }

}