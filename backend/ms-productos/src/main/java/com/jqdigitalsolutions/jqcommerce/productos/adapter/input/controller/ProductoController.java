package com.jqdigitalsolutions.jqcommerce.productos.adapter.input.controller;

import com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto.ProductoRequest;
import com.jqdigitalsolutions.jqcommerce.productos.adapter.input.dto.ProductoResponse;
import com.jqdigitalsolutions.jqcommerce.productos.application.service.*;
import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Producto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(
                    ProductoController.class
            );

    private final RegistrarProductoUseCase
            registrarProductoUseCase;
    private final ListarProductoUseCase
            listarProductoUseCase;
    private final BuscarProductoPorIdUseCase buscarProductoPorIdUseCase;
    private final ActualizarProductoUseCase actualizarProductoUseCase;
    private final DesactivarProductoUseCase desactivarProductoUseCase;
    private final ActivarProductoUseCase activarProductoUseCase;
    public ProductoController(
            RegistrarProductoUseCase registrarProductoUseCase,
            ListarProductoUseCase listarProductoUseCase,
            BuscarProductoPorIdUseCase buscarProductoPorIdUseCase,
            ActualizarProductoUseCase actualizarProductoUseCase,
            DesactivarProductoUseCase desactivarProductoUseCase,
            ActivarProductoUseCase activarProductoUseCase) {

        this.registrarProductoUseCase =
                registrarProductoUseCase;

        this.listarProductoUseCase =
                listarProductoUseCase;
        this.buscarProductoPorIdUseCase = buscarProductoPorIdUseCase;
        this.actualizarProductoUseCase = actualizarProductoUseCase;
        this.desactivarProductoUseCase=desactivarProductoUseCase;
        this.activarProductoUseCase = activarProductoUseCase;
    }

    @PostMapping
    public ProductoResponse registrarProducto(
            @RequestBody ProductoRequest request) {

        LOGGER.info(
                "Registrando producto {}",
                request.codigo()
        );

        Producto producto =
                new Producto();

        producto.setCategoriaId(
                request.categoriaId()
        );

        producto.setUnidadId(
                request.unidadId()
        );

        producto.setCodigo(
                request.codigo()
        );

        producto.setNombre(
                request.nombre()
        );

        producto.setDescripcion(
                request.descripcion()
        );

        producto.setPrecioVenta(
                request.precioVenta()
        );

        producto.setStockMinimo(
                request.stockMinimo()
        );

        Producto guardado =
                registrarProductoUseCase.ejecutar(producto);

        return new ProductoResponse(
                guardado.getIdProducto(),
                guardado.getCategoriaId(),
                guardado.getUnidadId(),
                guardado.getCodigo(),
                guardado.getNombre(),
                guardado.getDescripcion(),
                guardado.getPrecioVenta(),
                guardado.getStockMinimo(),
                guardado.getEstado()
        );

    }

    @GetMapping
    public List<ProductoResponse> listarProductos() {

        LOGGER.info(
                "Consultando listado de productos"
        );

        List<Producto> productos = listarProductoUseCase.ejecutar();

        return productos.stream()
                .map(producto ->
                        new ProductoResponse(
                                producto.getIdProducto(),
                                producto.getCategoriaId(),
                                producto.getUnidadId(),
                                producto.getCodigo(),
                                producto.getNombre(),
                                producto.getDescripcion(),
                                producto.getPrecioVenta(),
                                producto.getStockMinimo(),
                                producto.getEstado()
                        )
                )
                .toList();

    }

    @GetMapping("/{id}")
    public ProductoResponse buscarPorId(@PathVariable Long id) {

        LOGGER.info("Consultando producto con id {}", id);

        Producto producto = buscarProductoPorIdUseCase
                .ejecutar(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Producto no encontrado"
                        ));

        return new ProductoResponse(
                producto.getIdProducto(),
                producto.getCategoriaId(),
                producto.getUnidadId(),
                producto.getCodigo(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecioVenta(),
                producto.getStockMinimo(),
                producto.getEstado()
        );

    }
    @PutMapping("/{id}")
    public ProductoResponse actualizarProducto(
            @PathVariable Long id,
            @RequestBody ProductoRequest request) {

        LOGGER.info("Actualizando producto con id {}", id);

        Producto producto = new Producto();

        producto.setIdProducto(id);
        producto.setCategoriaId(request.categoriaId());
        producto.setUnidadId(request.unidadId());
        producto.setCodigo(request.codigo());
        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecioVenta(request.precioVenta());
        producto.setStockMinimo(request.stockMinimo());

        Producto actualizado =
                actualizarProductoUseCase.ejecutar(producto);

        return new ProductoResponse(
                actualizado.getIdProducto(),
                actualizado.getCategoriaId(),
                actualizado.getUnidadId(),
                actualizado.getCodigo(),
                actualizado.getNombre(),
                actualizado.getDescripcion(),
                actualizado.getPrecioVenta(),
                actualizado.getStockMinimo(),
                actualizado.getEstado()
        );

    }
    @PatchMapping("/{id}/desactivar")
    public void desactivarProducto(@PathVariable Long id) {

        LOGGER.info("Desactivando producto con id {}", id);

        desactivarProductoUseCase.ejecutar(id);

    }
    @PatchMapping("/{id}/activar")
    public void activarProducto(@PathVariable Long id) {

        LOGGER.info("Activando producto con id {}", id);

        activarProductoUseCase.ejecutar(id);

    }
}