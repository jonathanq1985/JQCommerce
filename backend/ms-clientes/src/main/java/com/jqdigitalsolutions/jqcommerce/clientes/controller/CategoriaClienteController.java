package com.jqdigitalsolutions.jqcommerce.clientes.controller;

import com.jqdigitalsolutions.jqcommerce.clientes.dto.CategoriaClienteRequest;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.CategoriaClienteResponse;
import com.jqdigitalsolutions.jqcommerce.clientes.entity.CategoriaClienteEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.service.CategoriaClienteService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias-clientes")
public class CategoriaClienteController {

    private final CategoriaClienteService service;

    public CategoriaClienteController(
            CategoriaClienteService service) {

        this.service = service;

    }

    @PostMapping
    public CategoriaClienteResponse registrar(
            @RequestBody CategoriaClienteRequest request) {

        CategoriaClienteEntity entity =
                CategoriaClienteEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .porcentajeDescuento(
                                request.porcentajeDescuento()
                        )
                        .build();

        CategoriaClienteEntity guardado =
                service.registrar(entity);

        return new CategoriaClienteResponse(
                guardado.getIdCategoria(),
                guardado.getCodigo(),
                guardado.getNombre(),
                guardado.getDescripcion(),
                guardado.getPorcentajeDescuento(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<CategoriaClienteResponse> listar() {

        return service.listar()
                .stream()
                .map(c ->
                        new CategoriaClienteResponse(
                                c.getIdCategoria(),
                                c.getCodigo(),
                                c.getNombre(),
                                c.getDescripcion(),
                                c.getPorcentajeDescuento(),
                                c.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public CategoriaClienteResponse buscarPorId(
            @PathVariable Long id) {

        CategoriaClienteEntity c =
                service.buscarPorId(id);

        return new CategoriaClienteResponse(
                c.getIdCategoria(),
                c.getCodigo(),
                c.getNombre(),
                c.getDescripcion(),
                c.getPorcentajeDescuento(),
                c.getEstado()
        );

    }
    @PutMapping("/{id}")
    public CategoriaClienteResponse actualizar(
            @PathVariable Long id,
            @RequestBody CategoriaClienteRequest request) {

        CategoriaClienteEntity entity =
                CategoriaClienteEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .porcentajeDescuento(
                                request.porcentajeDescuento()
                        )
                        .build();

        CategoriaClienteEntity actualizada =
                service.actualizar(id, entity);

        return new CategoriaClienteResponse(
                actualizada.getIdCategoria(),
                actualizada.getCodigo(),
                actualizada.getNombre(),
                actualizada.getDescripcion(),
                actualizada.getPorcentajeDescuento(),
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