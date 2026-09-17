package com.jqdigitalsolutions.jqcommerce.productos.infrastructure.adapter;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoPrecio;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoPrecioRepositoryPort;
import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.entity.ProductoPrecioEntity;
import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.repository.ProductoPrecioJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductoPrecioRepositoryAdapter
        implements ProductoPrecioRepositoryPort {

    private final ProductoPrecioJpaRepository productoPrecioJpaRepository;

    public ProductoPrecioRepositoryAdapter(
            ProductoPrecioJpaRepository productoPrecioJpaRepository) {

        this.productoPrecioJpaRepository = productoPrecioJpaRepository;

    }

    @Override
    public ProductoPrecio guardar(ProductoPrecio productoPrecio) {

        ProductoPrecioEntity entity =ProductoPrecioEntity.builder()
                        .productoId(productoPrecio.getProductoId())
                        .precio(productoPrecio.getPrecio())
                        .fechaInicio(productoPrecio.getFechaInicio())
                        .fechaFin(productoPrecio.getFechaFin())
                        .estado(productoPrecio.getEstado())
                        .build();

        ProductoPrecioEntity guardado =productoPrecioJpaRepository.save(entity);

        productoPrecio.setIdPrecio(guardado.getIdPrecio());

        return productoPrecio;

    }

    @Override
    public ProductoPrecio actualizar(
            ProductoPrecio productoPrecio) {

        return null;

    }

    @Override
    public List<ProductoPrecio> listar() {

        return List.of();

    }

    @Override
    public Optional<ProductoPrecio> buscarPorId(
            Long idPrecio) {

        return Optional.empty();

    }

    @Override
    public void desactivar(Long idPrecio) {
    }

    @Override
    public void activar(Long idPrecio) {
    }

}