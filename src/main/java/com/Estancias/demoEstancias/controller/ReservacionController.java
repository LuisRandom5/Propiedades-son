package com.Estancias.demoEstancias.controller;

import com.Estancias.demoEstancias.model.Reservacion;
import com.Estancias.demoEstancias.service.ReservacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservaciones")
public class ReservacionController {

    private final ReservacionService reservacionService;

    @Autowired
    public ReservacionController(ReservacionService reservacionService) {
        this.reservacionService = reservacionService;
    }

    @GetMapping
    public ResponseEntity<List<Reservacion>> getAllReservaciones() {
        List<Reservacion> reservaciones = reservacionService.getAllReservaciones();
        return new ResponseEntity<>(reservaciones, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservacion> getReservacionById(@PathVariable Integer id) {
        return reservacionService.getReservacionById(id)
                .map(reservacion -> new ResponseEntity<>(reservacion, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Reservacion> createReservacion(@RequestBody Reservacion reservacion) {
        Reservacion newReservacion = reservacionService.saveReservacion(reservacion);
        return new ResponseEntity<>(newReservacion, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservacion> updateReservacion(@PathVariable Integer id, @RequestBody Reservacion reservacionDetails) {
        try {
            Reservacion updatedReservacion = reservacionService.updateReservacion(id, reservacionDetails);
            return new ResponseEntity<>(updatedReservacion, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteReservacion(@PathVariable Integer id) {
        try {
            reservacionService.deleteReservacion(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
