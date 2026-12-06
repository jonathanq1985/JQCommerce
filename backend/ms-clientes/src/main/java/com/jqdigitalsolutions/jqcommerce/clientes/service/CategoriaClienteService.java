package com.jqdigitalsolutions.jqcommerce.clientes.service;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.CategoriaClienteEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.repository.CategoriaClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaClienteService {

    private final CategoriaClienteRepository repository;

    public CategoriaClienteService(
            CategoriaClienteRepository repository) {

        this.repository = repository;

    }

    public CategoriaClienteEntity registrar(
            CategoriaClienteEntity categoria) {

        return repository.save(categoria);

    }

    public List<CategoriaClienteEntity> listar() {

        return repository.findAll();

    }

    public CategoriaClienteEntity buscarPorId(
            Long idCategoria) {

        return repository.findById(idCategoria)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Categoria no encontrada"
                        ));
    }
    public CategoriaClienteEntity actualizar(
            Long idCategoria,
            CategoriaClienteEntity categoriaActualizada) {

        CategoriaClienteEntity categoria =
                buscarPorId(idCategoria);

        categoria.setCodigo(
                categoriaActualizada.getCodigo()
        );

        categoria.setNombre(
                categoriaActualizada.getNombre()
        );

        categoria.setDescripcion(
                categoriaActualizada.getDescripcion()
        );

        categoria.setPorcentajeDescuento(
                categoriaActualizada.getPorcentajeDescuento()
        );

        return repository.save(categoria);

    }
    public void activar(Long idCategoria) {

        CategoriaClienteEntity categoria =
                buscarPorId(idCategoria);

        categoria.setEstado(true);

        repository.save(categoria);

    }


    public void desactivar(Long idCategoria) {

        CategoriaClienteEntity categoria =
                buscarPorId(idCategoria);

        categoria.setEstado(false);

        repository.save(categoria);

    }

}