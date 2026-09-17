package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.port.MarcaRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class DesactivarMarcaUseCase {
    private final MarcaRepositoryPort marcaRepositoryPort;

    public DesactivarMarcaUseCase(MarcaRepositoryPort marcaRepositoryPort) {

        this.marcaRepositoryPort = marcaRepositoryPort;

    }

    public void ejecutar(Long idMarca) {

        marcaRepositoryPort.desactivar(idMarca);

    }

}