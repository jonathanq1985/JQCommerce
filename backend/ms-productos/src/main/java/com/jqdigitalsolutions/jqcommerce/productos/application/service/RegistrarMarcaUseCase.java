package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Marca;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.MarcaRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class RegistrarMarcaUseCase {

    private final MarcaRepositoryPort marcaRepositoryPort;

    public RegistrarMarcaUseCase(
            MarcaRepositoryPort marcaRepositoryPort) {

        this.marcaRepositoryPort = marcaRepositoryPort;

    }

    public Marca ejecutar(Marca marca) {

        marca.setEstado(true);

        return marcaRepositoryPort.guardar(marca);

    }

}