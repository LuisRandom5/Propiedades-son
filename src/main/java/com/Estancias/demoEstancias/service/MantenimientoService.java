package com.Estancias.demoEstancias.service;

import com.Estancias.demoEstancias.model.Mantenimiento;
import com.Estancias.demoEstancias.repository.MantenimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MantenimientoService {

    private final MantenimientoRepository mantenimientoRepository;

    @Autowired
    public MantenimientoService(MantenimientoRepository mantenimientoRepository) {
        this.mantenimientoRepository = mantenimientoRepository;
    }

    public List<Mantenimiento> getAllMantenimientos() {
        return mantenimientoRepository.findAll();
    }

    public Optional<Mantenimiento> getMantenimientoById(Integer id) {
        return mantenimientoRepository.findById(id);
    }

    public Mantenimiento saveMantenimiento(Mantenimiento mantenimiento) {
        return mantenimientoRepository.save(mantenimiento);
    }

    public void deleteMantenimiento(Integer id) {
        mantenimientoRepository.deleteById(id);
    }

    public Mantenimiento updateMantenimiento(Integer id, Mantenimiento mantenimientoDetails) {
        Mantenimiento mantenimiento = mantenimientoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mantenimiento no encontrado con id: " + id));

        mantenimiento.setTipoMantenimiento(mantenimientoDetails.getTipoMantenimiento());
        mantenimiento.setDescripcion(mantenimientoDetails.getDescripcion());
        mantenimiento.setFechaProgramada(mantenimientoDetails.getFechaProgramada());
        mantenimiento.setFechaCompletada(mantenimientoDetails.getFechaCompletada());
        mantenimiento.setCosto(mantenimientoDetails.getCosto());
        mantenimiento.setEstado(mantenimientoDetails.getEstado());
        mantenimiento.setEmpresaResponsable(mantenimientoDetails.getEmpresaResponsable());

        return mantenimientoRepository.save(mantenimiento);
    }
}
