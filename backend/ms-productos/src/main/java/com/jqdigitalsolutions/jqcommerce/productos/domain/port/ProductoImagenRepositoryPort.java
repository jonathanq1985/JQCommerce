package com.jqdigitalsolutions.jqcommerce.productos.domain.port;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoImagen;

import java.util.List;
import java.util.Optional;

public interface ProductoImagenRepositoryPort {
    ProductoImagen guardar(ProductoImagen productoImagen);
    List<ProductoImagen> listar();
    Optional<ProductoImagen> buscarPorId(Long idImagen);
    ProductoImagen actualizar(ProductoImagen productoImagen);
     void desactivar(Long idImagen) ;
    void activar(Long idImagen);
}
