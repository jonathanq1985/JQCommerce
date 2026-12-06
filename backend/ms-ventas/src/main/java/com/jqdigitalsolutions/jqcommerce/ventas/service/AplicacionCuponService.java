package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.AplicacionCuponEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.AplicacionCuponRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AplicacionCuponService {

    private final AplicacionCuponRepository repository;

    public AplicacionCuponService(AplicacionCuponRepository repository) {

        this.repository = repository;

    }

    public AplicacionCuponEntity registrar(AplicacionCuponEntity entity) {

        return repository.save(entity);

    }

    public List<AplicacionCuponEntity> listar() {

        return repository.findAll();

    }

    public AplicacionCuponEntity buscarPorId(Long idAplicacionCupon) {

        return repository.findById(idAplicacionCupon)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Aplicación de cupón no encontrada"
                        ));

    }

    public AplicacionCuponEntity actualizar(Long idAplicacionCupon, AplicacionCuponEntity actualizado) {

        AplicacionCuponEntity entity =
                buscarPorId(idAplicacionCupon);

        entity.setIdCarrito(
                actualizado.getIdCarrito()
        );

        entity.setIdClienteCupon(
                actualizado.getIdClienteCupon()
        );

        entity.setPorcentajeDescuento(
                actualizado.getPorcentajeDescuento()
        );

        entity.setMontoDescuento(
                actualizado.getMontoDescuento()
        );

        return repository.save(entity);

    }

    public void activar(Long idAplicacionCupon) {

        AplicacionCuponEntity entity =
                buscarPorId(idAplicacionCupon);

        entity.setEstado(true);

        repository.save(entity);

    }

    public void desactivar(Long idAplicacionCupon) {

        AplicacionCuponEntity entity =
                buscarPorId(idAplicacionCupon);

        entity.setEstado(false);

        repository.save(entity);

    }

}