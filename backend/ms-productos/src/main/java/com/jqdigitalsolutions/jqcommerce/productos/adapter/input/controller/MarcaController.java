package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.controller;

import com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto.MarcaRequest;
import com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto.MarcaResponse;
import com.jqdigitalsolutions.jqcommerce.productos.application.service.*;
import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Marca;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/marcas")
public class MarcaController {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    MarcaController.class
            );

    private final RegistrarMarcaUseCase registrarMarcaUseCase;
    private final ListarMarcaUseCase listarMarcaUseCase;
    private final BuscarMarcaPorIdUseCase buscarMarcaPorIdUseCase;
    private final DesactivarMarcaUseCase desactivarMarcaUseCase;
    private final ActivarMarcaUseCase activarMarcaUseCase;
    public MarcaController(
            RegistrarMarcaUseCase registrarMarcaUseCase,
            ListarMarcaUseCase listarMarcaUseCase,
            BuscarMarcaPorIdUseCase buscarMarcaPorIdUseCase,
            DesactivarMarcaUseCase desactivarMarcaUseCase,
            ActivarMarcaUseCase activarMarcaUseCase) {

        this.registrarMarcaUseCase = registrarMarcaUseCase;
        this.listarMarcaUseCase = listarMarcaUseCase;
        this.buscarMarcaPorIdUseCase = buscarMarcaPorIdUseCase;
        this.desactivarMarcaUseCase = desactivarMarcaUseCase;
        this.activarMarcaUseCase = activarMarcaUseCase;
    }

    @PostMapping
    public MarcaResponse registrarMarca(
            @RequestBody MarcaRequest request) {

        LOGGER.info(
                "Registrando marca {}",
                request.codigo()
        );

        Marca marca = new Marca();

        marca.setCodigo(request.codigo());
        marca.setNombre(request.nombre());
        marca.setDescripcion(request.descripcion());

        Marca guardada =
                registrarMarcaUseCase.ejecutar(marca);

        return new MarcaResponse(
                guardada.getIdMarca(),
                guardada.getCodigo(),
                guardada.getNombre(),
                guardada.getDescripcion(),
                guardada.getEstado()
        );

    }
    @GetMapping
    public List<MarcaResponse> listarMarcas() {

        LOGGER.info("Consultando listado de marcas");

        List<Marca> marcas =
                listarMarcaUseCase.ejecutar();

        return marcas.stream()
                .map(marca -> new MarcaResponse(
                        marca.getIdMarca(),
                        marca.getCodigo(),
                        marca.getNombre(),
                        marca.getDescripcion(),
                        marca.getEstado()
                ))
                .toList();

    }
    @GetMapping("/{id}")
    public MarcaResponse buscarPorId(@PathVariable Long id) {

        LOGGER.info("Consultando marca con id {}", id);

        Marca marca = buscarMarcaPorIdUseCase
                .ejecutar(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Marca no encontrada"
                        ));

        return new MarcaResponse(
                marca.getIdMarca(),
                marca.getCodigo(),
                marca.getNombre(),
                marca.getDescripcion(),
                marca.getEstado()
        );

    }
    @PatchMapping("/{id}/desactivar")
    public void desactivarMarca(@PathVariable Long id) {

        LOGGER.info("Desactivando marca con id {}", id);

        desactivarMarcaUseCase.ejecutar(id);

    }
    @PatchMapping("/{id}/activar")
    public void activarMarca(@PathVariable Long id) {

        LOGGER.info("Activando marca con id {}", id);
        activarMarcaUseCase.ejecutar(id);

    }

}