package com.jqdigitalsolutions.jqcommerce.ventas.controller;

import com.jqdigitalsolutions.jqcommerce.ventas.dto.CajaRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.CajaResponse;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.CierreCajaRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.dto.EgresoCajaRequest;
import com.jqdigitalsolutions.jqcommerce.ventas.entity.CajaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.service.CajaService;

import com.jqdigitalsolutions.jqcommerce.ventas.service.MovimientoCajaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cajas")
public class CajaController {

    private final CajaService service;

    private final MovimientoCajaService
            movimientoCajaService;

    public CajaController(
            CajaService service,
            MovimientoCajaService movimientoCajaService) {

        this.service = service;
        this.movimientoCajaService =
                movimientoCajaService;

    }

    @PostMapping
    public CajaResponse registrar(@RequestBody CajaRequest request) {

        CajaEntity entity = CajaEntity.builder().idEmpresa(request.idEmpresa())
                        .saldoInicial(request.saldoInicial()).build();

        CajaEntity guardado = service.registrar(entity);
        return new CajaResponse(
                guardado.getIdCaja(),
                guardado.getIdEmpresa(),
                guardado.getFechaApertura(),
                guardado.getFechaCierre(),
                guardado.getSaldoInicial(),
                guardado.getSaldoFinal(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<CajaResponse> listar() {

        return service.listar()
                .stream()
                .map(entity ->
                        new CajaResponse(
                                entity.getIdCaja(),
                                entity.getIdEmpresa(),
                                entity.getFechaApertura(),
                                entity.getFechaCierre(),
                                entity.getSaldoInicial(),
                                entity.getSaldoFinal(),
                                entity.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public CajaResponse buscarPorId(
            @PathVariable Long id) {

        CajaEntity entity =service.buscarPorId(id);
        return new CajaResponse(
                entity.getIdCaja(),
                entity.getIdEmpresa(),
                entity.getFechaApertura(),
                entity.getFechaCierre(),
                entity.getSaldoInicial(),
                entity.getSaldoFinal(),
                entity.getEstado()
        );
    }

    @PutMapping("/{id}")
    public CajaResponse actualizar(
            @PathVariable Long id,
            @RequestBody CajaRequest request) {

        CajaEntity entity =
                CajaEntity.builder()
                        .idEmpresa(request.idEmpresa())
                        .saldoInicial(request.saldoInicial()).build();

        CajaEntity actualizada =service.actualizar(id, entity);
        return new CajaResponse(
                actualizada.getIdCaja(),
                actualizada.getIdEmpresa(),
                actualizada.getFechaApertura(),
                actualizada.getFechaCierre(),
                actualizada.getSaldoInicial(),
                actualizada.getSaldoFinal(),
                actualizada.getEstado()
        );

    }

    @PatchMapping("/{id}/cerrar")
    public void cerrarCaja(@PathVariable Long id) {
       service.cerrarCaja(id);
    }

    /**
     * Registra un egreso de caja
     * y actualiza el saldo disponible.
     */
    @PostMapping("/egreso")
    public void registrarEgreso(@RequestBody EgresoCajaRequest request) {
        movimientoCajaService.registrarEgreso(
                        request.idCaja(),
                        request.monto(),
                        request.descripcion());
        service.registrarEgresoCaja(
                request.idCaja(),
                request.monto()
        );
    }
    /**
     * Permite abrir una caja para iniciar
     * operaciones comerciales.
     */
    @PatchMapping("/{id}/abrir")
    public void abrirCaja(@PathVariable Long id) {
        service.abrirCaja(id);

    }
    /**
     * Realiza el cierre de caja.
     */
    @PostMapping("/cerrar")
    public void cerrarCaja(@RequestBody CierreCajaRequest request) {

        service.cerrarCaja(request.idCaja(), request.saldoCierre());

    }
}
