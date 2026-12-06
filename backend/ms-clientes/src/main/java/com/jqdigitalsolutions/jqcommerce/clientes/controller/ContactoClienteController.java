package com.jqdigitalsolutions.jqcommerce.clientes.controller;

import com.jqdigitalsolutions.jqcommerce.clientes.dto.ContactoClienteRequest;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.ContactoClienteResponse;
import com.jqdigitalsolutions.jqcommerce.clientes.entity.ContactoClienteEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.service.ContactoClienteService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;

import java.util.List;

@RestController
@RequestMapping("/api/v1/contactos-clientes")
public class ContactoClienteController {

    private final ContactoClienteService service;

    public ContactoClienteController(
            ContactoClienteService service) {

        this.service = service;

    }

    @PostMapping
    public ContactoClienteResponse registrar(
            @RequestBody ContactoClienteRequest request) {

        ContactoClienteEntity entity =
                ContactoClienteEntity.builder()
                        .idCliente(request.idCliente())
                        .nombres(request.nombres())
                        .apellidos(request.apellidos())
                        .cargo(request.cargo())
                        .correo(request.correo())
                        .telefono(request.telefono())
                        .principal(request.principal())
                        .build();

        ContactoClienteEntity guardado =
                service.registrar(entity);

        return new ContactoClienteResponse(
                guardado.getIdContacto(),
                guardado.getIdCliente(),
                guardado.getNombres(),
                guardado.getApellidos(),
                guardado.getCargo(),
                guardado.getCorreo(),
                guardado.getTelefono(),
                guardado.getPrincipal(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<ContactoClienteResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new ContactoClienteResponse(
                                entity.getIdContacto(),
                                entity.getIdCliente(),
                                entity.getNombres(),
                                entity.getApellidos(),
                                entity.getCargo(),
                                entity.getCorreo(),
                                entity.getTelefono(),
                                entity.getPrincipal(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public ContactoClienteResponse buscarPorId(
            @PathVariable Long id) {

        ContactoClienteEntity entity =
                service.buscarPorId(id);

        return new ContactoClienteResponse(
                entity.getIdContacto(),
                entity.getIdCliente(),
                entity.getNombres(),
                entity.getApellidos(),
                entity.getCargo(),
                entity.getCorreo(),
                entity.getTelefono(),
                entity.getPrincipal(),
                entity.getEstado()
        );

    }

    @PatchMapping("/{id}/activar")
    public void activar(
            @PathVariable Long id) {

        service.activar(id);

    }

    @PatchMapping("/{id}/desactivar")
    public void desactivar(
            @PathVariable Long id) {

        service.desactivar(id);

    }

    @PutMapping("/{id}")
    public ContactoClienteResponse actualizar(
            @PathVariable Long id,
            @RequestBody ContactoClienteRequest request) {

        ContactoClienteEntity entity =
                ContactoClienteEntity.builder()
                        .idCliente(request.idCliente())
                        .nombres(request.nombres())
                        .apellidos(request.apellidos())
                        .cargo(request.cargo())
                        .correo(request.correo())
                        .telefono(request.telefono())
                        .principal(request.principal())
                        .build();

        ContactoClienteEntity actualizado =
                service.actualizar(id, entity);

        return new ContactoClienteResponse(
                actualizado.getIdContacto(),
                actualizado.getIdCliente(),
                actualizado.getNombres(),
                actualizado.getApellidos(),
                actualizado.getCargo(),
                actualizado.getCorreo(),
                actualizado.getTelefono(),
                actualizado.getPrincipal(),
                actualizado.getEstado()
        );

    }
}