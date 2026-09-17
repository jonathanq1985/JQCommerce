package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.MarcaRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class ActivarMarcaUseCase {

    private final MarcaRepositoryPort marcaRepositoryPort;

    public ActivarMarcaUseCase(
            MarcaRepositoryPort marcaRepositoryPort) {

        this.marcaRepositoryPort = marcaRepositoryPort;

    }

    public void ejecutar(Long idMarca) {

        marcaRepositoryPort.activar(idMarca);

    }

}