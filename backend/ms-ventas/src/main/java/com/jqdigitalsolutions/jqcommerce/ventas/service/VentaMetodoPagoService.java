package com.jqdigitalsolutions.jqcommerce.ventas.service;

import com.jqdigitalsolutions.jqcommerce.ventas.entity.VentaMetodoPagoEntity;
import com.jqdigitalsolutions.jqcommerce.ventas.repository.VentaMetodoPagoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentaMetodoPagoService {

    private final VentaMetodoPagoRepository repository;

    public VentaMetodoPagoService(
            VentaMetodoPagoRepository repository) {

        this.repository = repository;

    }

    public VentaMetodoPagoEntity registrar(
            VentaMetodoPagoEntity entity) {

        return repository.save(entity);

    }

    public List<VentaMetodoPagoEntity> listar() {

        return repository.findAll();

    }

    public VentaMetodoPagoEntity buscarPorId(
            Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Metodo de pago de venta no encontrado"
                        ));

    }

}