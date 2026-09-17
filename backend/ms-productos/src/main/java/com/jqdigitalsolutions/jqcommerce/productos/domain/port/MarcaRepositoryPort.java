package com.jqdigitalsolutions.jqcommerce.productos.domain.port;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Marca;

import java.util.List;
import java.util.Optional;

public interface MarcaRepositoryPort {

    Marca guardar(Marca marca);

    Marca actualizar(Marca marca);

    List<Marca> listar();

    Optional<Marca> buscarPorId(Long idMarca);

    void desactivar(Long idMarca);

    void activar(Long idMarca);

}