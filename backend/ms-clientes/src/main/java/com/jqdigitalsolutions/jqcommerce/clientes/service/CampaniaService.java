package com.jqdigitalsolutions.jqcommerce.clientes.service;

import com.jqdigitalsolutions.jqcommerce.clientes.entity.CampaniaEntity;
import com.jqdigitalsolutions.jqcommerce.clientes.repository.CampaniaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampaniaService {

    private final CampaniaRepository repository;

    public CampaniaService(
            CampaniaRepository repository) {

        this.repository = repository;

    }

    public CampaniaEntity registrar(
            CampaniaEntity campania) {

        return repository.save(campania);

    }

    public List<CampaniaEntity> listar() {

        return repository.findAll();

    }

    public CampaniaEntity buscarPorId(
            Long idCampania) {

        return repository.findById(idCampania)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Campaña no encontrada"
                        ));

    }
    public CampaniaEntity actualizar(
            Long idCampania,
            CampaniaEntity campaniaActualizada) {

        CampaniaEntity campania =
                buscarPorId(idCampania);

        campania.setCodigo(
                campaniaActualizada.getCodigo()
        );

        campania.setNombre(
                campaniaActualizada.getNombre()
        );

        campania.setDescripcion(
                campaniaActualizada.getDescripcion()
        );

        campania.setFechaInicio(
                campaniaActualizada.getFechaInicio()
        );

        campania.setFechaFin(
                campaniaActualizada.getFechaFin()
        );

        campania.setPorcentajeDescuento(
                campaniaActualizada.getPorcentajeDescuento()
        );

        return repository.save(campania);

    }
    public void activar(Long idCampania) {

        CampaniaEntity campania =
                buscarPorId(idCampania);

        campania.setEstado(true);

        repository.save(campania);

    }
    public void desactivar(Long idCampania) {

        CampaniaEntity campania =
                buscarPorId(idCampania);

        campania.setEstado(false);

        repository.save(campania);

    }



}