package com.jqdigitalsolutions.jqcommerce.productos.infrastructure.adapter;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.ProductoImagen;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.ProductoImagenRepositoryPort;
import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.entity.ProductoImagenEntity;
import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.repository.ProductoImagenJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductoImagenRepositoryAdapter  implements ProductoImagenRepositoryPort {

    private final ProductoImagenJpaRepository productoImagenJpaRepository;

    public ProductoImagenRepositoryAdapter(ProductoImagenJpaRepository productoImagenJpaRepository) {

        this.productoImagenJpaRepository = productoImagenJpaRepository;
    }

    @Override
    public ProductoImagen guardar(ProductoImagen productoImagen) {

        ProductoImagenEntity entity =
                ProductoImagenEntity.builder()
                        .productoId(productoImagen.getProductoId())
                        .nombreArchivo(productoImagen.getNombreArchivo())
                        .rutaArchivo(productoImagen.getRutaArchivo())
                        .imagenPrincipal(productoImagen.getImagenPrincipal())
                        .estado(productoImagen.getEstado())
                        .build();

        ProductoImagenEntity guardado =
                productoImagenJpaRepository.save(entity);

        productoImagen.setIdImagen(
                guardado.getIdImagen()
        );

        return productoImagen;

    }

    @Override
    public List<ProductoImagen> listar() {

        return productoImagenJpaRepository.findAll()
                .stream()
                .map(entity -> new ProductoImagen(
                        entity.getIdImagen(),
                        entity.getProductoId(),
                        entity.getNombreArchivo(),
                        entity.getRutaArchivo(),
                        entity.getImagenPrincipal(),
                        entity.getEstado()
                ))
                .toList();

    }

    @Override
    public Optional<ProductoImagen> buscarPorId(Long idImagen) {

        return productoImagenJpaRepository
                .findById(idImagen)
                .map(entity -> new ProductoImagen(
                        entity.getIdImagen(),
                        entity.getProductoId(),
                        entity.getNombreArchivo(),
                        entity.getRutaArchivo(),
                        entity.getImagenPrincipal(),
                        entity.getEstado()
                ));

    }

    /**
     * Actualiza la información de una imagen
     * asociada a un producto.
     */
    @Override
    public ProductoImagen actualizar(ProductoImagen productoImagen) {

        ProductoImagenEntity entity =
                productoImagenJpaRepository
                        .findById(
                                productoImagen.getIdImagen()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Imagen no encontrada"
                                ));

        entity.setProductoId(
                productoImagen.getProductoId()
        );

        entity.setNombreArchivo(
                productoImagen.getNombreArchivo()
        );

        entity.setRutaArchivo(
                productoImagen.getRutaArchivo()
        );

        entity.setImagenPrincipal(
                productoImagen.getImagenPrincipal()
        );

        productoImagenJpaRepository.save(entity);

        return productoImagen;

    }

    @Override
    public void desactivar(Long idImagen) {

        ProductoImagenEntity entity =
                productoImagenJpaRepository
                        .findById(idImagen)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Imagen no encontrada"
                                ));

        entity.setEstado(false);

        productoImagenJpaRepository.save(entity);

    }

    @Override
    public void activar(Long idImagen) {

        ProductoImagenEntity entity =
                productoImagenJpaRepository
                        .findById(idImagen)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Imagen no encontrada"
                                ));

        entity.setEstado(true);

        productoImagenJpaRepository.save(entity);

    }
}