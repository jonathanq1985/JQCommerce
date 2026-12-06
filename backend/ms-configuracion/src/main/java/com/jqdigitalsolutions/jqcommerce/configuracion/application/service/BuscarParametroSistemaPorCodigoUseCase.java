package com.jqdigitalsolutions.jqcommerce.configuracion.application.service;

import com.jqdigitalsolutions.jqcommerce.configuracion.domain.model.ParametroSistema;
import com.jqdigitalsolutions.jqcommerce.configuracion.domain.port.ParametroSistemaRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BuscarParametroSistemaPorCodigoUseCase {

    private final ParametroSistemaRepositoryPort
            parametroSistemaRepositoryPort;

    public BuscarParametroSistemaPorCodigoUseCase(ParametroSistemaRepositoryPort parametroSistemaRepositoryPort) {
        this.parametroSistemaRepositoryPort = parametroSistemaRepositoryPort;
    }

    public Optional<ParametroSistema> ejecutar(String codigo) {

        return parametroSistemaRepositoryPort.buscarPorCodigo(codigo);

    }

}