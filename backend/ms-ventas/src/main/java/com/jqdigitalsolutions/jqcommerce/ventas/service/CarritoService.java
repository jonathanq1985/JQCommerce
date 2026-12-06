package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.CarritoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.CarritoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarritoService {

    private final CarritoRepository repository;

    public CarritoService(
            CarritoRepository repository) {

        this.repository = repository;

    }

    public CarritoEntity registrar(
            CarritoEntity entity) {

        return repository.save(entity);

    }

    public List<CarritoEntity> listar() {

        return repository.findAll();

    }

    public CarritoEntity buscarPorId(
            Long idCarrito) {

        return repository.findById(idCarrito)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Carrito no encontrado"
                        ));

    }

    public CarritoEntity actualizar(Long idCarrito, CarritoEntity carritoActualizado) {

        CarritoEntity carrito = buscarPorId(idCarrito);
        carrito.setIdCliente(carritoActualizado.getIdCliente());
        return repository.save(carrito);

    }

    public void activar(Long idCarrito) {
        CarritoEntity carrito =buscarPorId(idCarrito);
        carrito.setEstado(true);
        repository.save(carrito);

    }

    public void desactivar(Long idCarrito) {

        CarritoEntity carrito =buscarPorId(idCarrito);
        carrito.setEstado(false);
        repository.save(carrito);

    }

}