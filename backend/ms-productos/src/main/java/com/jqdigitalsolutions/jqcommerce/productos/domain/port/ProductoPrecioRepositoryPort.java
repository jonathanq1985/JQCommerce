package com.jqdigitalsolutions.jqcommerce.productos.domain.port;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoPrecio;

import java.util.List;
import java.util.Optional;

/**
 * Puerto responsable de las operaciones
 * de persistencia de precios.
 */
public interface ProductoPrecioRepositoryPort {

    ProductoPrecio guardar(ProductoPrecio productoPrecio);

    ProductoPrecio actualizar(ProductoPrecio productoPrecio);

    List<ProductoPrecio> listar();

    Optional<ProductoPrecio> buscarPorId(Long idPrecio);

    void desactivar(Long idPrecio);

    void activar(Long idPrecio);

}