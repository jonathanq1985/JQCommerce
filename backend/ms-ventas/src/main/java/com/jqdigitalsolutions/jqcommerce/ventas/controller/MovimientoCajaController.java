package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.MovimientoCajaRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.MovimientoCajaResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.MovimientoCajaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.MovimientoCajaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movimientos-caja")
public class MovimientoCajaController {

    private final MovimientoCajaService service;

    public MovimientoCajaController(MovimientoCajaService service) {

        this.service = service;

    }

    @PostMapping
    public MovimientoCajaResponse registrar(@RequestBody MovimientoCajaRequest request) {

        MovimientoCajaEntity entity =
                MovimientoCajaEntity.builder()
                        .idCaja(request.idCaja())
                        .tipoMovimiento(
                                request.tipoMovimiento()
                        )
                        .monto(request.monto())
                        .descripcion(
                                request.descripcion()
                        )
                        .build();

        MovimientoCajaEntity guardado = service.registrar(entity);
        return new MovimientoCajaResponse(
                guardado.getIdMovimientoCaja(),
                guardado.getIdCaja(),
                guardado.getTipoMovimiento(),
                guardado.getMonto(),
                guardado.getDescripcion(),
                guardado.getFechaMovimiento()
        );
    }

    @GetMapping
    public List<MovimientoCajaResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new MovimientoCajaResponse(
                                entity.getIdMovimientoCaja(),
                                entity.getIdCaja(),
                                entity.getTipoMovimiento(),
                                entity.getMonto(),
                                entity.getDescripcion(),
                                entity.getFechaMovimiento()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public MovimientoCajaResponse buscarPorId(@PathVariable Long id) {

        MovimientoCajaEntity entity = service.buscarPorId(id);
        return new MovimientoCajaResponse(
                entity.getIdMovimientoCaja(),
                entity.getIdCaja(),
                entity.getTipoMovimiento(),
                entity.getMonto(),
                entity.getDescripcion(),
                entity.getFechaMovimiento()
        );
    }

    @PutMapping("/{id}")
    public MovimientoCajaResponse actualizar(
            @PathVariable Long id,
            @RequestBody MovimientoCajaRequest request) {

        MovimientoCajaEntity entity =
                MovimientoCajaEntity.builder()
                        .idCaja(request.idCaja())
                        .tipoMovimiento(request.tipoMovimiento())
                        .monto(request.monto())
                        .descripcion(request.descripcion())
                        .build();

        MovimientoCajaEntity actualizado = service.actualizar(id, entity);

        return new MovimientoCajaResponse(
                actualizado.getIdMovimientoCaja(),
                actualizado.getIdCaja(),
                actualizado.getTipoMovimiento(),
                actualizado.getMonto(),
                actualizado.getDescripcion(),
                actualizado.getFechaMovimiento()
        );

    }

}
