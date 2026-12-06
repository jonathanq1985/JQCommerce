package com.jqdigitalsolutions.jqcommerce.clientes.controller;

import com.jqdigitalsolutions.jqcommerce.clientes.dto.CampaniaRequest;
import com.jqdigitalsolutions.jqcommerce.clientes.dto.CampaniaResponse;
import com.jqdigitalsolutions.jqcommerce.clientes.entity.CampaniaEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.service.CampaniaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/campanias")
public class CampaniaController {

    private final CampaniaService campaniaService;

    public CampaniaController(
            CampaniaService campaniaService) {

        this.campaniaService = campaniaService;

    }

    @PostMapping
    public CampaniaResponse registrar(
            @RequestBody CampaniaRequest request) {

        CampaniaEntity campania =
                CampaniaEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .fechaInicio(request.fechaInicio())
                        .fechaFin(request.fechaFin())
                        .porcentajeDescuento(
                                request.porcentajeDescuento()
                        )
                        .build();

        CampaniaEntity guardada =
                campaniaService.registrar(campania);

        return new CampaniaResponse(
                guardada.getIdCampania(),
                guardada.getCodigo(),
                guardada.getNombre(),
                guardada.getDescripcion(),
                guardada.getFechaInicio(),
                guardada.getFechaFin(),
                guardada.getPorcentajeDescuento(),
                guardada.getEstado()
        );

    }

    @GetMapping
    public List<CampaniaResponse> listar() {

        return campaniaService.listar()
                .stream()
                .map(campania ->
                        new CampaniaResponse(
                                campania.getIdCampania(),
                                campania.getCodigo(),
                                campania.getNombre(),
                                campania.getDescripcion(),
                                campania.getFechaInicio(),
                                campania.getFechaFin(),
                                campania.getPorcentajeDescuento(),
                                campania.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public CampaniaResponse buscarPorId(
            @PathVariable Long id) {

        CampaniaEntity campania =
                campaniaService.buscarPorId(id);

        return new CampaniaResponse(
                campania.getIdCampania(),
                campania.getCodigo(),
                campania.getNombre(),
                campania.getDescripcion(),
                campania.getFechaInicio(),
                campania.getFechaFin(),
                campania.getPorcentajeDescuento(),
                campania.getEstado()
        );

    }
    @PutMapping("/{id}")
    public CampaniaResponse actualizar(
            @PathVariable Long id,
            @RequestBody CampaniaRequest request) {

        CampaniaEntity entity =
                CampaniaEntity.builder()
                        .codigo(request.codigo())
                        .nombre(request.nombre())
                        .descripcion(request.descripcion())
                        .fechaInicio(request.fechaInicio())
                        .fechaFin(request.fechaFin())
                        .porcentajeDescuento(
                                request.porcentajeDescuento()
                        )
                        .build();

        CampaniaEntity actualizada =
                campaniaService.actualizar(id, entity);

        return new CampaniaResponse(
                actualizada.getIdCampania(),
                actualizada.getCodigo(),
                actualizada.getNombre(),
                actualizada.getDescripcion(),
                actualizada.getFechaInicio(),
                actualizada.getFechaFin(),
                actualizada.getPorcentajeDescuento(),
                actualizada.getEstado()
        );

    }
    @PatchMapping("/{id}/activar")
    public void activar(@PathVariable Long id) {
        campaniaService.activar(id);
    }
    @PatchMapping("/{id}/desactivar")
    public void desactivar(
            @PathVariable Long id) {

        campaniaService.desactivar(id);

    }

}