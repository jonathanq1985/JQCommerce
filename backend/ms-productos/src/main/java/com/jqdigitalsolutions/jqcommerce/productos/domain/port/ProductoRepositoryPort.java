package com.jqdigitalsolutions.jqcommerce.productos.domain.port;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoRepositoryPort {

    Producto guardar(Producto producto);

    List<Producto> listar();

    Optional<Producto> buscarPorId(Long idProducto);
    Producto actualizar(Producto producto);
    void desactivar(Long idProducto);
    void activar(Long idProducto);
}