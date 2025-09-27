package com.Estancias.demoEstancias.service;

import com.Estancias.demoEstancias.model.PropiedadServicio;
import com.Estancias.demoEstancias.model.PropiedadServicioId;
import com.Estancias.demoEstancias.repository.PropiedadServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PropiedadServicioService {

    private final PropiedadServicioRepository propiedadServicioRepository;

    @Autowired
    public PropiedadServicioService(PropiedadServicioRepository propiedadServicioRepository) {
        this.propiedadServicioRepository = propiedadServicioRepository;
    }

    public List<PropiedadServicio> getAllPropiedadServicios() {
        return propiedadServicioRepository.findAll();
    }

    public Optional<PropiedadServicio> getPropiedadServicioById(PropiedadServicioId id) {
        return propiedadServicioRepository.findById(id);
    }

    public PropiedadServicio savePropiedadServicio(PropiedadServicio propiedadServicio) {
        return propiedadServicioRepository.save(propiedadServicio);
    }

    public void deletePropiedadServicio(PropiedadServicioId id) {
        propiedadServicioRepository.deleteById(id);
    }

    public PropiedadServicio updatePropiedadServicio(PropiedadServicioId id, PropiedadServicio propiedadServicioDetails) {
        PropiedadServicio propiedadServicio = propiedadServicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PropiedadServicio no encontrado con id: " + id));

        propiedadServicio.setIncluidoPrecioBase(propiedadServicioDetails.isIncluidoPrecioBase());
        propiedadServicio.setCostoAdicional(propiedadServicioDetails.getCostoAdicional());

        return propiedadServicioRepository.save(propiedadServicio);
    }
}
