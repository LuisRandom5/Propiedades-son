package com.Estancias.demoEstancias.service;

import com.Estancias.demoEstancias.model.Propiedad;
import com.Estancias.demoEstancias.repository.PropiedadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PropiedadService {

    private final PropiedadRepository propiedadRepository;

    @Autowired
    public PropiedadService(PropiedadRepository propiedadRepository) {
        this.propiedadRepository = propiedadRepository;
    }

    public List<Propiedad> getAllPropiedades() {
        return propiedadRepository.findAll();
    }

    public Optional<Propiedad> getPropiedadById(Integer id) {
        return propiedadRepository.findById(id);
    }

    public Propiedad savePropiedad(Propiedad propiedad) {
        return propiedadRepository.save(propiedad);
    }

    public void deletePropiedad(Integer id) {
        propiedadRepository.deleteById(id);
    }

    public Propiedad updatePropiedad(Integer id, Propiedad propiedadDetails) {
        Propiedad propiedad = propiedadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Propiedad no encontrada con id: " + id));

        propiedad.setTipoPropiedad(propiedadDetails.getTipoPropiedad());
        propiedad.setDireccion(propiedadDetails.getDireccion());
        propiedad.setCiudad(propiedadDetails.getCiudad());
        propiedad.setEstado(propiedadDetails.getEstado());
        propiedad.setCodigoPostal(propiedadDetails.getCodigoPostal());
        propiedad.setNumHabitaciones(propiedadDetails.getNumHabitaciones());
        propiedad.setNumBanos(propiedadDetails.getNumBanos());
        propiedad.setAreaM2(propiedadDetails.getAreaM2());
        propiedad.setPrecioBaseNoche(propiedadDetails.getPrecioBaseNoche());
        propiedad.setDescripcion(propiedadDetails.getDescripcion());
        propiedad.setDisponible(propiedadDetails.getDisponible());
        // El propietario asociado no se suele cambiar, pero se podría añadir si es necesario

        return propiedadRepository.save(propiedad);
    }
}
