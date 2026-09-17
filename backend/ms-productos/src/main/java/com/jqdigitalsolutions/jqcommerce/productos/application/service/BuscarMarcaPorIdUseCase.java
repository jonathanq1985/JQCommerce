package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Marca;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.MarcaRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BuscarMarcaPorIdUseCase {

    private final MarcaRepositoryPort marcaRepositoryPort;

    public BuscarMarcaPorIdUseCase(
            MarcaRepositoryPort marcaRepositoryPort) {

        this.marcaRepositoryPort = marcaRepositoryPort;

    }

    public Optional<Marca> ejecutar(Long idMarca) {

        return marcaRepositoryPort.buscarPorId(idMarca);

    }

}