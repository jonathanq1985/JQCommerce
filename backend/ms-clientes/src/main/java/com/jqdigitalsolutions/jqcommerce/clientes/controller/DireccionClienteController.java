package com.jqdigitalsolutions.jqcommerce.clientes.controller;

import com.jqdigitalsolutions.jqcommerce.clientes.dto.DireccionClienteRequest;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.DireccionClienteResponse;
import com.jqdigitalsolutions.jqcommerce.clientes.entity.DireccionClienteEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.service.DireccionClienteService;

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
@RequestMapping("/api/v1/direcciones-clientes")
public class DireccionClienteController {

    private final DireccionClienteService service;

    public DireccionClienteController(
            DireccionClienteService service) {

        this.service = service;

    }

    @PostMapping
    public DireccionClienteResponse registrar(
            @RequestBody DireccionClienteRequest request) {

        DireccionClienteEntity entity =
                DireccionClienteEntity.builder()
                        .idCliente(request.idCliente())
                        .departamento(request.departamento())
                        .provincia(request.provincia())
                        .distrito(request.distrito())
                        .direccion(request.direccion())
                        .referencia(request.referencia())
                        .principal(request.principal())
                        .build();

        DireccionClienteEntity guardado =
                service.registrar(entity);

        return new DireccionClienteResponse(
                guardado.getIdDireccion(),
                guardado.getIdCliente(),
                guardado.getDepartamento(),
                guardado.getProvincia(),
                guardado.getDistrito(),
                guardado.getDireccion(),
                guardado.getReferencia(),
                guardado.getPrincipal(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<DireccionClienteResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new DireccionClienteResponse(
                                entity.getIdDireccion(),
                                entity.getIdCliente(),
                                entity.getDepartamento(),
                                entity.getProvincia(),
                                entity.getDistrito(),
                                entity.getDireccion(),
                                entity.getReferencia(),
                                entity.getPrincipal(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public DireccionClienteResponse buscarPorId(
            @PathVariable Long id) {

        DireccionClienteEntity entity =
                service.buscarPorId(id);

        return new DireccionClienteResponse(
                entity.getIdDireccion(),
                entity.getIdCliente(),
                entity.getDepartamento(),
                entity.getProvincia(),
                entity.getDistrito(),
                entity.getDireccion(),
                entity.getReferencia(),
                entity.getPrincipal(),
                entity.getEstado()
        );

    }
    @PutMapping("/{id}")
    public DireccionClienteResponse actualizar(
            @PathVariable Long id,
            @RequestBody DireccionClienteRequest request) {

        DireccionClienteEntity entity =
                DireccionClienteEntity.builder()
                        .idCliente(request.idCliente())
                        .departamento(request.departamento())
                        .provincia(request.provincia())
                        .distrito(request.distrito())
                        .direccion(request.direccion())
                        .referencia(request.referencia())
                        .principal(request.principal())
                        .build();

        DireccionClienteEntity actualizada =
                service.actualizar(id, entity);

        return new DireccionClienteResponse(
                actualizada.getIdDireccion(),
                actualizada.getIdCliente(),
                actualizada.getDepartamento(),
                actualizada.getProvincia(),
                actualizada.getDistrito(),
                actualizada.getDireccion(),
                actualizada.getReferencia(),
                actualizada.getPrincipal(),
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