package com.jqdigitalsolutions.jqcommerce.clientes.controller;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.ClientePuntosRequest;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.ClientePuntosResponse;
import com.jqdigitalsolutions.jqcommerce.clientes.entity.ClientePuntosEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.service.ClientePuntosService;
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
@RequestMapping("/api/v1/clientes-puntos")
public class ClientePuntosController {

    private final ClientePuntosService service;

    public ClientePuntosController(
            ClientePuntosService service) {

        this.service = service;

    }

    @PostMapping
    public ClientePuntosResponse registrar(
            @RequestBody ClientePuntosRequest request) {

        ClientePuntosEntity entity =
                ClientePuntosEntity.builder()
                        .idCliente(request.idCliente())
                        .puntosAcumulados(request.puntosAcumulados())
                        .puntosCanjeados(request.puntosCanjeados())
                        .saldoPuntos(request.saldoPuntos())
                        .build();

        ClientePuntosEntity guardado =
                service.registrar(entity);

        return new ClientePuntosResponse(
                guardado.getIdPuntos(),
                guardado.getIdCliente(),
                guardado.getPuntosAcumulados(),
                guardado.getPuntosCanjeados(),
                guardado.getSaldoPuntos(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<ClientePuntosResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new ClientePuntosResponse(
                                entity.getIdPuntos(),
                                entity.getIdCliente(),
                                entity.getPuntosAcumulados(),
                                entity.getPuntosCanjeados(),
                                entity.getSaldoPuntos(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public ClientePuntosResponse buscarPorId(
            @PathVariable Long id) {

        ClientePuntosEntity entity =
                service.buscarPorId(id);

        return new ClientePuntosResponse(
                entity.getIdPuntos(),
                entity.getIdCliente(),
                entity.getPuntosAcumulados(),
                entity.getPuntosCanjeados(),
                entity.getSaldoPuntos(),
                entity.getEstado()
        );

    }
    @PutMapping("/{id}")
    public ClientePuntosResponse actualizar(
            @PathVariable Long id,
            @RequestBody ClientePuntosRequest request) {

        ClientePuntosEntity entity =
                ClientePuntosEntity.builder()
                        .idCliente(request.idCliente())
                        .puntosAcumulados(
                                request.puntosAcumulados()
                        )
                        .puntosCanjeados(
                                request.puntosCanjeados()
                        )
                        .saldoPuntos(
                                request.saldoPuntos()
                        )
                        .build();

        ClientePuntosEntity actualizado =
                service.actualizar(id, entity);

        return new ClientePuntosResponse(
                actualizado.getIdPuntos(),
                actualizado.getIdCliente(),
                actualizado.getPuntosAcumulados(),
                actualizado.getPuntosCanjeados(),
                actualizado.getSaldoPuntos(),
                actualizado.getEstado()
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