package com.jqdigitalsolutions.jqcommerce.productos.domain.port;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoStock;

import java.util.List;
import java.util.Optional;

/**
 * Puerto responsable de las operaciones
 * de persistencia de stock.
 */
public interface ProductoStockRepositoryPort {

    ProductoStock guardar(ProductoStock productoStock);

    ProductoStock actualizar(ProductoStock productoStock);

    List<ProductoStock> listar();

    Optional<ProductoStock> buscarPorId(Long idStock);

    void desactivar(Long idStock);

    void activar(Long idStock);

}