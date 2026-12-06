package com.jqdigitalsolutions.jqcommerce.clientes.controller;

import com.jqdigitalsolutions.jqcommerce.clientes.dto.CampaniaClienteRequest;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.CampaniaClienteResponse;
import com.jqdigitalsolutions.jqcommerce.clientes.entity.CampaniaClienteEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.service.CampaniaClienteService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/campanias-clientes")
public class CampaniaClienteController {

    private final CampaniaClienteService service;

    public CampaniaClienteController(
            CampaniaClienteService service) {

        this.service = service;

    }

    @PostMapping
    public CampaniaClienteResponse registrar(
            @RequestBody CampaniaClienteRequest request) {

        CampaniaClienteEntity entity =
                CampaniaClienteEntity.builder()
                        .idCampania(request.idCampania())
                        .idCliente(request.idCliente())
                        .build();

        CampaniaClienteEntity guardado =
                service.registrar(entity);

        return new CampaniaClienteResponse(
                guardado.getIdCampaniaCliente(),
                guardado.getIdCampania(),
                guardado.getIdCliente(),
                guardado.getFechaAsignacion(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<CampaniaClienteResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new CampaniaClienteResponse(
                                entity.getIdCampaniaCliente(),
                                entity.getIdCampania(),
                                entity.getIdCliente(),
                                entity.getFechaAsignacion(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public CampaniaClienteResponse buscarPorId(
            @PathVariable Long id) {

        CampaniaClienteEntity entity =
                service.buscarPorId(id);

        return new CampaniaClienteResponse(
                entity.getIdCampaniaCliente(),
                entity.getIdCampania(),
                entity.getIdCliente(),
                entity.getFechaAsignacion(),
                entity.getEstado()
        );

    }

}