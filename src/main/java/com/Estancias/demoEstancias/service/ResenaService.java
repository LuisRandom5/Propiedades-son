package com.Estancias.demoEstancias.service;

import com.Estancias.demoEstancias.model.Resena;
import com.Estancias.demoEstancias.repository.ResenaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResenaService {

    private final ResenaRepository resenaRepository;

    @Autowired
    public ResenaService(ResenaRepository resenaRepository) {
        this.resenaRepository = resenaRepository;
    }

    public List<Resena> getAllResenas() {
        return resenaRepository.findAll();
    }

    public Optional<Resena> getResenaById(Integer id) {
        return resenaRepository.findById(id);
    }

    public Resena saveResena(Resena resena) {
        return resenaRepository.save(resena);
    }

    public void deleteResena(Integer id) {
        resenaRepository.deleteById(id);
    }

    public Resena updateResena(Integer id, Resena resenaDetails) {
        Resena resena = resenaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reseña no encontrada con id: " + id));

        resena.setCalificacion(resenaDetails.getCalificacion());
        resena.setComentario(resenaDetails.getComentario());
        resena.setFechaResena(resenaDetails.getFechaResena());
        resena.setVisible(resenaDetails.getVisible());

        return resenaRepository.save(resena);
    }
}
