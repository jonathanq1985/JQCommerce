package com.jqdigitalsolutions.jqcommerce.productos.infrastructure.adapter;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Producto;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoRepositoryPort;
import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.entity.ProductoEntity;
import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.repository.ProductoJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductoRepositoryAdapter
        implements ProductoRepositoryPort {

    private final ProductoJpaRepository productoJpaRepository;

    public ProductoRepositoryAdapter(
            ProductoJpaRepository productoJpaRepository) {

        this.productoJpaRepository =
                productoJpaRepository;

    }

    @Override
    public Producto guardar(Producto producto) {

        ProductoEntity entity =
                ProductoEntity.builder()
                        .categoriaId(producto.getCategoriaId())
                        .unidadId(producto.getUnidadId())
                        .codigo(producto.getCodigo())
                        .nombre(producto.getNombre())
                        .descripcion(producto.getDescripcion())
                        .precioVenta(producto.getPrecioVenta())
                        .stockMinimo(producto.getStockMinimo())
                        .estado(producto.getEstado())
                        .build();

        ProductoEntity guardado =  productoJpaRepository.save(entity);
        producto.setIdProducto(guardado.getIdProducto());
        return producto;

    }

    @Override
    public List<Producto> listar() {

        return productoJpaRepository.findAll()
                .stream()
                .map(entity -> new Producto(
                        entity.getIdProducto(),
                        entity.getCategoriaId(),
                        entity.getUnidadId(),
                        entity.getCodigo(),
                        entity.getNombre(),
                        entity.getDescripcion(),
                        entity.getPrecioVenta(),
                        entity.getStockMinimo(),
                        entity.getEstado()
                ))
                .toList();

    }

    @Override
    public Optional<Producto> buscarPorId(Long idProducto) {

        return productoJpaRepository
                .findById(idProducto)
                .map(entity -> new Producto(
                        entity.getIdProducto(),
                        entity.getCategoriaId(),
                        entity.getUnidadId(),
                        entity.getCodigo(),
                        entity.getNombre(),
                        entity.getDescripcion(),
                        entity.getPrecioVenta(),
                        entity.getStockMinimo(),
                        entity.getEstado()
                ));

    }
    @Override
    public Producto actualizar(Producto producto) {

        ProductoEntity entity = productoJpaRepository
                .findById(producto.getIdProducto())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Producto no encontrado"
                        ));

        entity.setCategoriaId(producto.getCategoriaId());
        entity.setUnidadId(producto.getUnidadId());
        entity.setCodigo(producto.getCodigo());
        entity.setNombre(producto.getNombre());
        entity.setDescripcion(producto.getDescripcion());
        entity.setPrecioVenta(producto.getPrecioVenta());
        entity.setStockMinimo(producto.getStockMinimo());

        productoJpaRepository.save(entity);

        return producto;

    }
    @Override
    public void desactivar(Long idProducto) {

        ProductoEntity entity = productoJpaRepository
                .findById(idProducto)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Producto no encontrado"
                        ));

        entity.setEstado(false);

        productoJpaRepository.save(entity);

    }
    @Override
    public void activar(Long idProducto) {
        ProductoEntity entity = productoJpaRepository
                .findById(idProducto)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Producto no encontrado"
                        ));

        entity.setEstado(true);
        productoJpaRepository.save(entity);

    }


}