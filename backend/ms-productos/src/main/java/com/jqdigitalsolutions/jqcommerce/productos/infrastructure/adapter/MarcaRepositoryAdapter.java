package com.jqdigitalsolutions.jqcommerce.productos.infrastructure.adapter;

import com.jqdigitalsolutions.jqcommerce.productos.domain.model.Marca;
import com.jqdigitalsolutions.jqcommerce.productos.domain.port.MarcaRepositoryPort;
import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.entity.MarcaEntity;
import com.jqdigitalsolutions.jqcommerce.productos.infrastructure.repository.MarcaJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class MarcaRepositoryAdapter
        implements MarcaRepositoryPort {

    private final MarcaJpaRepository marcaJpaRepository;

    public MarcaRepositoryAdapter(
            MarcaJpaRepository marcaJpaRepository) {

        this.marcaJpaRepository = marcaJpaRepository;

    }

    @Override
    public Marca guardar(Marca marca) {

        MarcaEntity entity = MarcaEntity.builder()
                .codigo(marca.getCodigo())
                .nombre(marca.getNombre())
                .descripcion(marca.getDescripcion())
                .estado(marca.getEstado())
                .build();

        MarcaEntity guardado =
                marcaJpaRepository.save(entity);

        marca.setIdMarca(
                guardado.getIdMarca()
        );

        return marca;

    }

    @Override
    public Marca actualizar(Marca marca) {

        MarcaEntity entity = marcaJpaRepository
                .findById(marca.getIdMarca())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Marca no encontrada"
                        ));

        entity.setCodigo(marca.getCodigo());
        entity.setNombre(marca.getNombre());
        entity.setDescripcion(marca.getDescripcion());

        marcaJpaRepository.save(entity);

        return marca;

    }

    @Override
    public List<Marca> listar() {
        return marcaJpaRepository.findAll()
                .stream()
                .map(entity -> new Marca(
                        entity.getIdMarca(),
                        entity.getCodigo(),
                        entity.getNombre(),
                        entity.getDescripcion(),
                        entity.getEstado()
                ))
                .toList();

    }
    @Override
    public Optional<Marca> buscarPorId(Long idMarca) {

        return marcaJpaRepository
                .findById(idMarca)
                .map(entity -> new Marca(
                        entity.getIdMarca(),
                        entity.getCodigo(),
                        entity.getNombre(),
                        entity.getDescripcion(),
                        entity.getEstado()
                ));

    }

    @Override
    public void desactivar(Long idMarca) {

        MarcaEntity entity = marcaJpaRepository
                .findById(idMarca)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Marca no encontrada"
                        ));

        entity.setEstado(false);
        marcaJpaRepository.save(entity);

    }
    @Override
    public void activar(Long idMarca) {
        MarcaEntity entity = marcaJpaRepository
                .findById(idMarca)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Marca no encontrada"
                        ));

        entity.setEstado(true);
        marcaJpaRepository.save(entity);

    }

}