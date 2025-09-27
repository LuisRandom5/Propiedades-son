package com.Estancias.demoEstancias.service;

import com.Estancias.demoEstancias.model.Reservacion;
import com.Estancias.demoEstancias.repository.ReservacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservacionService {

    private final ReservacionRepository reservacionRepository;

    @Autowired
    public ReservacionService(ReservacionRepository reservacionRepository) {
        this.reservacionRepository = reservacionRepository;
    }

    public List<Reservacion> getAllReservaciones() {
        return reservacionRepository.findAll();
    }

    public Optional<Reservacion> getReservacionById(Integer id) {
        return reservacionRepository.findById(id);
    }

    public Reservacion saveReservacion(Reservacion reservacion) {
        // Aquí iría la lógica de negocio, como verificar la disponibilidad
        // de la propiedad, calcular el precio total, etc.
        return reservacionRepository.save(reservacion);
    }

    public void deleteReservacion(Integer id) {
        reservacionRepository.deleteById(id);
    }

    public Reservacion updateReservacion(Integer id, Reservacion reservacionDetails) {
        Reservacion reservacion = reservacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservación no encontrada con id: " + id));

        reservacion.setFechaEntrada(reservacionDetails.getFechaEntrada());
        reservacion.setFechaSalida(reservacionDetails.getFechaSalida());
        reservacion.setNumHuespedes(reservacionDetails.getNumHuespedes());
        reservacion.setPrecioTotal(reservacionDetails.getPrecioTotal());
        reservacion.setEstadoReservacion(reservacionDetails.getEstadoReservacion());
        reservacion.setObservaciones(reservacionDetails.getObservaciones());

        return reservacionRepository.save(reservacion);
    }
}
