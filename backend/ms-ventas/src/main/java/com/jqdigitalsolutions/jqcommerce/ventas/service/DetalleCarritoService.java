package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.DetalleCarritoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.DetalleCarritoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleCarritoService {

    private final DetalleCarritoRepository repository;

    public DetalleCarritoService(DetalleCarritoRepository repository) {

        this.repository = repository;

    }

    public DetalleCarritoEntity registrar(
            DetalleCarritoEntity entity) {

        return repository.save(entity);

    }

    public List<DetalleCarritoEntity> listar() {

        return repository.findAll();

    }

    public DetalleCarritoEntity buscarPorId(Long idDetalleCarrito) {

        return repository.findById(idDetalleCarrito)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Detalle carrito no encontrado"
                        ));

    }

    public DetalleCarritoEntity actualizar(
            Long idDetalleCarrito,
            DetalleCarritoEntity actualizado) {

        DetalleCarritoEntity entity =
                buscarPorId(idDetalleCarrito);

        entity.setIdCarrito(
                actualizado.getIdCarrito()
        );

        entity.setIdProducto(
                actualizado.getIdProducto()
        );

        entity.setCantidad(
                actualizado.getCantidad()
        );

        entity.setPrecioUnitario(
                actualizado.getPrecioUnitario()
        );

        entity.setSubtotal(
                actualizado.getSubtotal()
        );

        return repository.save(entity);

    }

    public void activar(Long idDetalleCarrito) {

        DetalleCarritoEntity entity =
                buscarPorId(idDetalleCarrito);

        entity.setEstado(true);

        repository.save(entity);

    }

    public void desactivar(Long idDetalleCarrito) {

        DetalleCarritoEntity entity =
                buscarPorId(idDetalleCarrito);

        entity.setEstado(false);

        repository.save(entity);

    }

}