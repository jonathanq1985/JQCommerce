package com.jqdigitalsolutions.jqcommerce.clientes.service;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.CuponEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.repository.CuponRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuponService {

    private final CuponRepository repository;

    public CuponService(CuponRepository repository) {

        this.repository = repository;

    }

    public CuponEntity registrar(CuponEntity cupon) {

        return repository.save(cupon);

    }

    public List<CuponEntity> listar() {

        return repository.findAll();

    }

    public CuponEntity buscarPorId(Long idCupon) {
        return repository.findById(idCupon)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cupon no encontrado"
                        ));

    }
    public CuponEntity actualizar(
            Long idCupon,
            CuponEntity cuponActualizado) {

        CuponEntity cupon =
                buscarPorId(idCupon);

        cupon.setCodigo(
                cuponActualizado.getCodigo()
        );

        cupon.setDescripcion(
                cuponActualizado.getDescripcion()
        );

        cupon.setPorcentajeDescuento(
                cuponActualizado.getPorcentajeDescuento()
        );

        cupon.setFechaInicio(
                cuponActualizado.getFechaInicio()
        );

        cupon.setFechaFin(
                cuponActualizado.getFechaFin()
        );

        cupon.setCantidadMaxima(
                cuponActualizado.getCantidadMaxima()
        );

        return repository.save(cupon);

    }
    public void activar(Long idCupon) {

        CuponEntity cupon =
                buscarPorId(idCupon);

        cupon.setEstado(true);

        repository.save(cupon);

    }
    public void desactivar(Long idCupon) {

        CuponEntity cupon =
                buscarPorId(idCupon);

        cupon.setEstado(false);

        repository.save(cupon);

    }


}