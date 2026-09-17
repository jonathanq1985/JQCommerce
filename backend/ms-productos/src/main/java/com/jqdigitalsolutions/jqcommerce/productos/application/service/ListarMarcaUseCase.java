package com.jqdigitalsolutions.jqcommerce.productos.application.service;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Marca;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.MarcaRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarMarcaUseCase {

    private final MarcaRepositoryPort marcaRepositoryPort;

    public ListarMarcaUseCase(
            MarcaRepositoryPort marcaRepositoryPort) {

        this.marcaRepositoryPort = marcaRepositoryPort;

    }

    public List<Marca> ejecutar() {

        return marcaRepositoryPort.listar();

    }

}