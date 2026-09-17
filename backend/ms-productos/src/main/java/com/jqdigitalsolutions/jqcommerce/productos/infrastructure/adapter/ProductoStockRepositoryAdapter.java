package com.jqdigitalsolutions.jqcommerce.productos.infrastructure.adapter;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoStock;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoStockRepositoryPort;
import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.entity.ProductoStockEntity;
import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.repository.ProductoStockJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductoStockRepositoryAdapter
        implements ProductoStockRepositoryPort {

    private final ProductoStockJpaRepository productoStockJpaRepository;

    public ProductoStockRepositoryAdapter(
            ProductoStockJpaRepository productoStockJpaRepository) {

        this.productoStockJpaRepository = productoStockJpaRepository;

    }

    @Override
    public ProductoStock guardar(ProductoStock productoStock) {

        ProductoStockEntity entity =
                ProductoStockEntity.builder()
                        .idEmpresa(productoStock.getIdEmpresa())
                        .productoId(productoStock.getProductoId())
                        .stockActual(productoStock.getStockActual())
                        .stockMinimo(productoStock.getStockMinimo())
                        .stockMaximo(productoStock.getStockMaximo())
                        .estado(productoStock.getEstado())
                        .build();

        ProductoStockEntity guardado =
                productoStockJpaRepository.save(entity);

        productoStock.setIdStock(guardado.getIdStock());

        return productoStock;

    }

    @Override
    public ProductoStock actualizar( ProductoStock productoStock) {

        ProductoStockEntity entity = productoStockJpaRepository
                        .findById(productoStock.getIdStock())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Stock no encontrado"
                                ));

        entity.setIdEmpresa(productoStock.getIdEmpresa());
        entity.setProductoId(productoStock.getProductoId());
        entity.setStockActual(productoStock.getStockActual());
        entity.setStockMinimo(productoStock.getStockMinimo());
        entity.setStockMaximo(productoStock.getStockMaximo());
        productoStockJpaRepository.save(entity);
        return productoStock;

    }

    @Override
    public List<ProductoStock> listar() {
        return productoStockJpaRepository
                .findAll()
                .stream()
                .map(entity ->
                        new ProductoStock(
                                entity.getIdStock(),
                                entity.getIdEmpresa(),
                                entity.getProductoId(),
                                entity.getStockActual(),
                                entity.getStockMinimo(),
                                entity.getStockMaximo(),
                                entity.getEstado()
                        )
                )
                .toList();

    }
    @Override
    public Optional<ProductoStock> buscarPorId(Long idStock) {
        return productoStockJpaRepository
                .findById(idStock)
                .map(entity ->
                        new ProductoStock(
                                entity.getIdStock(),
                                entity.getIdEmpresa(),
                                entity.getProductoId(),
                                entity.getStockActual(),
                                entity.getStockMinimo(),
                                entity.getStockMaximo(),
                                entity.getEstado()
                        )
                );

    }

    @Override
    public void desactivar(Long idStock) {

        ProductoStockEntity entity = productoStockJpaRepository
                        .findById(idStock)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Stock no encontrado"
                                ));

        entity.setEstado(false);
        productoStockJpaRepository.save(entity);

    }

    @Override
    public void activar(Long idStock) {

        ProductoStockEntity entity =
                productoStockJpaRepository
                        .findById(idStock)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Stock no encontrado"
                                ));

        entity.setEstado(true);
        productoStockJpaRepository.save(entity);

    }

}