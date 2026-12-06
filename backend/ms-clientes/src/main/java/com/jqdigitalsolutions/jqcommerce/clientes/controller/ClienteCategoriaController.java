package com.jqdigitalsolutions.jqcommerce.clientes.controller;

import com.jqdigitalsolutions.jqcommerce.clientes.dto.ClienteCategoriaRequest;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.ClienteCategoriaResponse;
import com.jqdigitalsolutions.jqcommerce.clientes.entity.ClienteCategoriaEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.service.ClienteCategoriaService;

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
@RequestMapping("/api/v1/clientes-categorias")
public class ClienteCategoriaController {

    private final ClienteCategoriaService service;

    public ClienteCategoriaController(
            ClienteCategoriaService service) {

        this.service = service;

    }

    @PostMapping
    public ClienteCategoriaResponse registrar(
            @RequestBody ClienteCategoriaRequest request) {

        ClienteCategoriaEntity entity =
                ClienteCategoriaEntity.builder()
                        .idCliente(request.idCliente())
                        .idCategoria(request.idCategoria())
                        .fechaInicio(request.fechaInicio())
                        .fechaFin(request.fechaFin())
                        .build();

        ClienteCategoriaEntity guardado =
                service.registrar(entity);

        return new ClienteCategoriaResponse(
                guardado.getIdClienteCategoria(),
                guardado.getIdCliente(),
                guardado.getIdCategoria(),
                guardado.getFechaInicio(),
                guardado.getFechaFin(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<ClienteCategoriaResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new ClienteCategoriaResponse(
                                entity.getIdClienteCategoria(),
                                entity.getIdCliente(),
                                entity.getIdCategoria(),
                                entity.getFechaInicio(),
                                entity.getFechaFin(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public ClienteCategoriaResponse buscarPorId(
            @PathVariable Long id) {

        ClienteCategoriaEntity entity =
                service.buscarPorId(id);

        return new ClienteCategoriaResponse(
                entity.getIdClienteCategoria(),
                entity.getIdCliente(),
                entity.getIdCategoria(),
                entity.getFechaInicio(),
                entity.getFechaFin(),
                entity.getEstado()
        );

    }
    @PutMapping("/{id}")
    public ClienteCategoriaResponse actualizar(
            @PathVariable Long id,
            @RequestBody ClienteCategoriaRequest request) {

        ClienteCategoriaEntity entity =
                ClienteCategoriaEntity.builder()
                        .idCliente(request.idCliente())
                        .idCategoria(request.idCategoria())
                        .fechaInicio(request.fechaInicio())
                        .fechaFin(request.fechaFin())
                        .build();

        ClienteCategoriaEntity actualizada =
                service.actualizar(id, entity);

        return new ClienteCategoriaResponse(
                actualizada.getIdClienteCategoria(),
                actualizada.getIdCliente(),
                actualizada.getIdCategoria(),
                actualizada.getFechaInicio(),
                actualizada.getFechaFin(),
                actualizada.getEstado()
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

}