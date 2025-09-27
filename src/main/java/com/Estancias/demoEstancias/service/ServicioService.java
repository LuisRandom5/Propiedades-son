package com.Estancias.demoEstancias.service;

import com.Estancias.demoEstancias.model.Servicio;
import com.Estancias.demoEstancias.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioService {

    private final ServicioRepository servicioRepository;

    @Autowired
    public ServicioService(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    public List<Servicio> getAllServicios() {
        return servicioRepository.findAll();
    }

    public Optional<Servicio> getServicioById(Integer id) {
        return servicioRepository.findById(id);
    }

    public Servicio saveServicio(Servicio servicio) {
        return servicioRepository.save(servicio);
    }

    public void deleteServicio(Integer id) {
        servicioRepository.deleteById(id);
    }

    public Servicio updateServicio(Integer id, Servicio servicioDetails) {
        Servicio servicio = servicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado con id: " + id));

        servicio.setNombreServicio(servicioDetails.getNombreServicio());
        servicio.setDescripcion(servicioDetails.getDescripcion());
        servicio.setPrecio(servicioDetails.getPrecio());
        servicio.setTipoServicio(servicioDetails.getTipoServicio());
        servicio.setActivo(servicioDetails.getActivo());

        return servicioRepository.save(servicio);
    }
}
