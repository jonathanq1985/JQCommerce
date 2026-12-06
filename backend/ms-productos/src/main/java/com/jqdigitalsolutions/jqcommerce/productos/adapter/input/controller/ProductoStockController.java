package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.controller;

import com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto.ProductoStockRequest;
import com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto.ProductoStockResponse;
import com.jqdigitalsolutions.jqcommerce.productos.application.service.ActivarProductoStockUseCase;
import com.jqdigitalsolutions.jqcommerce.productos.application.service.ActualizarProductoStockUseCase;
import com.jqdigitalsolutions.jqcommerce.productos.application.service.BuscarProductoStockPorIdUseCase;
import com.jqdigitalsolutions.jqcommerce.productos.application.service.DesactivarProductoStockUseCase;
import com.jqdigitalsolutions.jqcommerce.productos.application.service.ListarProductoStockUseCase;
import com.jqdigitalsolutions.jqcommerce.productos.application.service.RegistrarProductoStockUseCase;
import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoStock;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestion
 * de stock de productos.
 */
@RestController
@RequestMapping("/api/v1/productos-stock")
public class ProductoStockController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProductoStockController.class);

    private final RegistrarProductoStockUseCase registrarProductoStockUseCase;
    private final ListarProductoStockUseCase listarProductoStockUseCase;
    private final BuscarProductoStockPorIdUseCase buscarProductoStockPorIdUseCase;
    private final ActualizarProductoStockUseCase actualizarProductoStockUseCase;
    private final DesactivarProductoStockUseCase desactivarProductoStockUseCase;
    private final ActivarProductoStockUseCase activarProductoStockUseCase;

    public ProductoStockController(
            RegistrarProductoStockUseCase registrarProductoStockUseCase,
            ListarProductoStockUseCase listarProductoStockUseCase,
            BuscarProductoStockPorIdUseCase buscarProductoStockPorIdUseCase,
            ActualizarProductoStockUseCase actualizarProductoStockUseCase,
            DesactivarProductoStockUseCase desactivarProductoStockUseCase,
            ActivarProductoStockUseCase activarProductoStockUseCase) {

        this.registrarProductoStockUseCase = registrarProductoStockUseCase;
        this.listarProductoStockUseCase = listarProductoStockUseCase;
        this.buscarProductoStockPorIdUseCase = buscarProductoStockPorIdUseCase;
        this.actualizarProductoStockUseCase = actualizarProductoStockUseCase;
        this.desactivarProductoStockUseCase = desactivarProductoStockUseCase;
        this.activarProductoStockUseCase = activarProductoStockUseCase;

    }
    /**
     * Registrar stock.
     */
    @PostMapping
    public ProductoStockResponse registrar(
            @RequestBody ProductoStockRequest request) {

        LOGGER.info("Registrando stock para producto {}", request.productoId());

        ProductoStock stock = new ProductoStock();

        stock.setIdEmpresa(request.idEmpresa());
        stock.setProductoId(request.productoId());
        stock.setStockActual(request.stockActual());
        stock.setStockMinimo(request.stockMinimo());
        stock.setStockMaximo(request.stockMaximo());

        ProductoStock guardado = registrarProductoStockUseCase.ejecutar(stock);
        return new ProductoStockResponse(
                guardado.getIdStock(),
                guardado.getIdEmpresa(),
                guardado.getProductoId(),
                guardado.getStockActual(),
                guardado.getStockMinimo(),
                guardado.getStockMaximo(),
                guardado.getEstado()
        );
    }
    /**
     * Listar stock.
     */
    @GetMapping
    public List<ProductoStockResponse> listar() {
        LOGGER.info("Consultando stock de productos");
        return listarProductoStockUseCase
                .ejecutar()
                .stream()
                .map(stock ->
                        new ProductoStockResponse(
                                stock.getIdStock(),
                                stock.getIdEmpresa(),
                                stock.getProductoId(),
                                stock.getStockActual(),
                                stock.getStockMinimo(),
                                stock.getStockMaximo(),
                                stock.getEstado()
                        )
                )
                .toList();
    }

    /**
     * Buscar stock por id.
     */
    @GetMapping("/{id}")
    public ProductoStockResponse buscarPorId(
            @PathVariable Long id) {

        LOGGER.info("Consultando stock con id {}", id);

        ProductoStock stock =
                buscarProductoStockPorIdUseCase
                        .ejecutar(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Stock no encontrado"
                                ));

        return new ProductoStockResponse(
                stock.getIdStock(),
                stock.getIdEmpresa(),
                stock.getProductoId(),
                stock.getStockActual(),
                stock.getStockMinimo(),
                stock.getStockMaximo(),
                stock.getEstado()
        );

    }

    /**
     * Actualizar stock.
     */
    @PutMapping("/{id}")
    public ProductoStockResponse actualizar(
            @PathVariable Long id,
            @RequestBody ProductoStockRequest request) {

        LOGGER.info("Actualizando stock con id {}", id);
        ProductoStock stock = new ProductoStock();
        stock.setIdStock(id);
        stock.setIdEmpresa(request.idEmpresa());
        stock.setProductoId(request.productoId());
        stock.setStockActual(request.stockActual());
        stock.setStockMinimo(request.stockMinimo());
        stock.setStockMaximo(request.stockMaximo());

        ProductoStock actualizado =actualizarProductoStockUseCase
                        .ejecutar(stock);
        return new ProductoStockResponse(
                actualizado.getIdStock(),
                actualizado.getIdEmpresa(),
                actualizado.getProductoId(),
                actualizado.getStockActual(),
                actualizado.getStockMinimo(),
                actualizado.getStockMaximo(),
                actualizado.getEstado()
        );
    }
    /**
     * Desactivar stock.
     */
    @PatchMapping("/{id}/desactivar")
    public void desactivar(
            @PathVariable Long id) {

        LOGGER.info("Desactivando stock con id {}", id);
        desactivarProductoStockUseCase.ejecutar(id);

    }

    /**
     * Activar stock.
     */
    @PatchMapping("/{id}/activar")
    public void activar(
            @PathVariable Long id) {

        LOGGER.info("Activando stock con id {}", id);
        activarProductoStockUseCase
                .ejecutar(id);

    }
    @PutMapping("/{id}/descontar-stock")
    public void descontarStock(@PathVariable Long id, @RequestParam Integer cantidad) {
        actualizarProductoStockUseCase.descontarStock(id, cantidad);

    }

}