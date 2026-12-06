package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.VentaEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.VentaRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentaService {

    private final VentaRepository repository;

    public VentaService(
            VentaRepository repository) {

        this.repository = repository;

    }

    public VentaEntity registrar(
            VentaEntity venta) {

        return repository.save(venta);

    }

    public List<VentaEntity> listar() {

        return repository.findAll();

    }

    public VentaEntity buscarPorId(
            Long idVenta) {

        return repository.findById(idVenta)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Venta no encontrada"
                        ));

    }

}