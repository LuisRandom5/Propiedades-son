package com.Estancias.demoEstancias.service;

import com.Estancias.demoEstancias.model.Propietario;
import com.Estancias.demoEstancias.repository.PropietarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PropietarioService {

    private final PropietarioRepository propietarioRepository;

    @Autowired
    public PropietarioService(PropietarioRepository propietarioRepository) {
        this.propietarioRepository = propietarioRepository;
    }

    public List<Propietario> getAllPropietarios() {
        return propietarioRepository.findAll();
    }

    public Optional<Propietario> getPropietarioById(Integer id) {
        return propietarioRepository.findById(id);
    }

    public Propietario savePropietario(Propietario propietario) {
        return propietarioRepository.save(propietario);
    }

    public void deletePropietario(Integer id) {
        propietarioRepository.deleteById(id);
    }

    public Propietario updatePropietario(Integer id, Propietario propietarioDetails) {
        Propietario propietario = propietarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Propietario no encontrado con id: " + id));

        propietario.setNombre(propietarioDetails.getNombre());
        propietario.setApellidos(propietarioDetails.getApellidos());
        propietario.setTelefono(propietarioDetails.getTelefono());
        propietario.setEmail(propietarioDetails.getEmail());
        propietario.setDireccion(propietarioDetails.getDireccion());
        propietario.setActivo(propietarioDetails.getActivo());

        return propietarioRepository.save(propietario);
    }
}
