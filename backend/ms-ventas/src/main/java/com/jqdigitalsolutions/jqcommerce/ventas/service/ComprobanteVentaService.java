package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.ComprobanteVentaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.ComprobanteVentaRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComprobanteVentaService {

    private final ComprobanteVentaRepository repository;

    public ComprobanteVentaService(
            ComprobanteVentaRepository repository) {

        this.repository = repository;

    }

    public ComprobanteVentaEntity registrar(
            ComprobanteVentaEntity entity) {

        return repository.save(entity);

    }

    public List<ComprobanteVentaEntity> listar() {

        return repository.findAll();

    }

    public ComprobanteVentaEntity buscarPorId(
            Long idComprobanteVenta) {

        return repository.findById(idComprobanteVenta)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Comprobante no encontrado"
                        ));

    }
    public ComprobanteVentaEntity actualizar(
            Long idComprobanteVenta,
            ComprobanteVentaEntity comprobanteActualizado) {

        ComprobanteVentaEntity comprobante =
                buscarPorId(idComprobanteVenta);

        comprobante.setIdVenta(
                comprobanteActualizado.getIdVenta()
        );

        comprobante.setIdTipoComprobante(
                comprobanteActualizado.getIdTipoComprobante()
        );

        comprobante.setIdSerieComprobante(
                comprobanteActualizado.getIdSerieComprobante()
        );

        comprobante.setNumero(
                comprobanteActualizado.getNumero()
        );

        return repository.save(comprobante);

    }
    public void activar(Long idComprobanteVenta) {

        ComprobanteVentaEntity comprobante =
                buscarPorId(idComprobanteVenta);

        comprobante.setEstado(true);

        repository.save(comprobante);

    }
    public void desactivar(Long idComprobanteVenta) {

        ComprobanteVentaEntity comprobante = buscarPorId(idComprobanteVenta);

        comprobante.setEstado(false);

        repository.save(comprobante);

    }


}