package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Marca;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.MarcaRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class ActualizarMarcaUseCase {

    private final MarcaRepositoryPort marcaRepositoryPort;

    public ActualizarMarcaUseCase(
            MarcaRepositoryPort marcaRepositoryPort) {

        this.marcaRepositoryPort = marcaRepositoryPort;

    }

    public Marca ejecutar(Marca marca) {

        return marcaRepositoryPort.actualizar(marca);

    }

}