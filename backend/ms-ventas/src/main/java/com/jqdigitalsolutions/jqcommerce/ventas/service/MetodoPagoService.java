package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.MetodoPagoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.MetodoPagoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MetodoPagoService {

    private final MetodoPagoRepository repository;

    public MetodoPagoService(
            MetodoPagoRepository repository) {

        this.repository = repository;

    }

    public MetodoPagoEntity registrar(
            MetodoPagoEntity entity) {

        return repository.save(entity);

    }

    public List<MetodoPagoEntity> listar() {

        return repository.findAll();

    }

    public MetodoPagoEntity buscarPorId(Long idMetodoPago) {

        return repository.findById(idMetodoPago)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Metodo de pago no encontrado"
                        ));

    }
    public MetodoPagoEntity actualizar(
            Long idMetodoPago,
            MetodoPagoEntity metodoActualizado) {

        MetodoPagoEntity metodo =
                buscarPorId(idMetodoPago);

        metodo.setCodigo(
                metodoActualizado.getCodigo()
        );

        metodo.setNombre(
                metodoActualizado.getNombre()
        );

        metodo.setDescripcion(
                metodoActualizado.getDescripcion()
        );

        return repository.save(metodo);

    }
    public void activar(Long idMetodoPago) {

        MetodoPagoEntity metodo =  buscarPorId(idMetodoPago);
        metodo.setEstado(true);
        repository.save(metodo);

    }
    public void desactivar(Long idMetodoPago) {

        MetodoPagoEntity metodo =buscarPorId(idMetodoPago);
        metodo.setEstado(false);
        repository.save(metodo);

    }
}