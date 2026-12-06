package com.jqdigitalsolutions.jqcommerce.clientes.controller;

import com.jqdigitalsolutions.jqcommerce.clientes.dto.ClienteCuponRequest;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.ClienteCuponResponse;
import com.jqdigitalsolutions.jqcommerce.clientes.entity.ClienteCuponEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.service.ClienteCuponService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes-cupones")
public class ClienteCuponController {

    private final ClienteCuponService service;

    public ClienteCuponController(
            ClienteCuponService service) {

        this.service = service;

    }

    @PostMapping
    public ClienteCuponResponse registrar(
            @RequestBody ClienteCuponRequest request) {

        ClienteCuponEntity entity =
                ClienteCuponEntity.builder()
                        .idCliente(request.idCliente())
                        .idCupon(request.idCupon())
                        .build();

        ClienteCuponEntity guardado =
                service.registrar(entity);

        return new ClienteCuponResponse(
                guardado.getIdClienteCupon(),
                guardado.getIdCliente(),
                guardado.getIdCupon(),
                guardado.getFechaAsignacion(),
                guardado.getFechaUso(),
                guardado.getUtilizado(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<ClienteCuponResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new ClienteCuponResponse(
                                entity.getIdClienteCupon(),
                                entity.getIdCliente(),
                                entity.getIdCupon(),
                                entity.getFechaAsignacion(),
                                entity.getFechaUso(),
                                entity.getUtilizado(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public ClienteCuponResponse buscarPorId(
            @PathVariable Long id) {

        ClienteCuponEntity entity =
                service.buscarPorId(id);

        return new ClienteCuponResponse(
                entity.getIdClienteCupon(),
                entity.getIdCliente(),
                entity.getIdCupon(),
                entity.getFechaAsignacion(),
                entity.getFechaUso(),
                entity.getUtilizado(),
                entity.getEstado()
        );

    }

}