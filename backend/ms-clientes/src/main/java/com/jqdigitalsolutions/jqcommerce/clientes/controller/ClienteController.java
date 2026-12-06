package com.jqdigitalsolutions.jqcommerce.clientes.controller;

import com.jqdigitalsolutions.jqcommerce.clientes.dto.ClienteRequest;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.ClienteResponse;
import com.jqdigitalsolutions.jqcommerce.clientes.entity.ClienteEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.service.ClienteService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador de gestión de clientes.
 */
@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }
    @PostMapping
    public ClienteResponse registrar(@RequestBody ClienteRequest request) {

        ClienteEntity cliente = ClienteEntity.builder()
                .idEmpresa(request.idEmpresa())
                .tipoDocumento(request.tipoDocumento())
                .numeroDocumento(request.numeroDocumento())
                .nombres(request.nombres())
                .apellidos(request.apellidos())
                .correo(request.correo())
                .telefono(request.telefono())
                .fechaNacimiento(request.fechaNacimiento())
                .build();

        ClienteEntity guardado = clienteService.registrar(cliente);
        return new ClienteResponse(
                guardado.getIdCliente(),
                guardado.getIdEmpresa(),
                guardado.getTipoDocumento(),
                guardado.getNumeroDocumento(),
                guardado.getNombres(),
                guardado.getApellidos(),
                guardado.getCorreo(),
                guardado.getTelefono(),
                guardado.getFechaNacimiento(),
                guardado.getEstado()
        );
    }

    @GetMapping
    public List<ClienteResponse> listar() {
        return clienteService.listar()
                .stream()
                .map(cliente ->
                        new ClienteResponse(
                                cliente.getIdCliente(),
                                cliente.getIdEmpresa(),
                                cliente.getTipoDocumento(),
                                cliente.getNumeroDocumento(),
                                cliente.getNombres(),
                                cliente.getApellidos(),
                                cliente.getCorreo(),
                                cliente.getTelefono(),
                                cliente.getFechaNacimiento(),
                                cliente.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public ClienteResponse buscarPorId(
            @PathVariable Long id) {

        ClienteEntity cliente =
                clienteService.buscarPorId(id);

        return new ClienteResponse(
                cliente.getIdCliente(),
                cliente.getIdEmpresa(),
                cliente.getTipoDocumento(),
                cliente.getNumeroDocumento(),
                cliente.getNombres(),
                cliente.getApellidos(),
                cliente.getCorreo(),
                cliente.getTelefono(),
                cliente.getFechaNacimiento(),
                cliente.getEstado()
        );

    }

    @PutMapping("/{id}")
    public ClienteResponse actualizar(
            @PathVariable Long id,
            @RequestBody ClienteRequest request) {

        ClienteEntity cliente =
                ClienteEntity.builder()
                        .idEmpresa(request.idEmpresa())
                        .tipoDocumento(request.tipoDocumento())
                        .numeroDocumento(request.numeroDocumento())
                        .nombres(request.nombres())
                        .apellidos(request.apellidos())
                        .correo(request.correo())
                        .telefono(request.telefono())
                        .fechaNacimiento(request.fechaNacimiento())
                        .build();
        ClienteEntity actualizado =clienteService.actualizar(id, cliente);
        return new ClienteResponse(
                actualizado.getIdCliente(),
                actualizado.getIdEmpresa(),
                actualizado.getTipoDocumento(),
                actualizado.getNumeroDocumento(),
                actualizado.getNombres(),
                actualizado.getApellidos(),
                actualizado.getCorreo(),
                actualizado.getTelefono(),
                actualizado.getFechaNacimiento(),
                actualizado.getEstado()
        );

    }
    @PatchMapping("/{id}/desactivar")
    public void desactivar(
            @PathVariable Long id) {

        clienteService.desactivar(id);

    }
    @PatchMapping("/{id}/activar")
    public void activar(
            @PathVariable Long id) {

        clienteService.activar(id);

    }


}