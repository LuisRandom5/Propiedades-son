package com.Estancias.demoEstancias.controller;

import com.Estancias.demoEstancias.model.PropiedadServicio;
import com.Estancias.demoEstancias.model.PropiedadServicioId;
import com.Estancias.demoEstancias.service.PropiedadServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/propiedad-servicios")
public class PropiedadServicioController {

    private final PropiedadServicioService propiedadServicioService;

    @Autowired
    public PropiedadServicioController(PropiedadServicioService propiedadServicioService) {
        this.propiedadServicioService = propiedadServicioService;
    }

    @GetMapping
    public ResponseEntity<List<PropiedadServicio>> getAllPropiedadServicios() {
        List<PropiedadServicio> propiedadServicios = propiedadServicioService.getAllPropiedadServicios();
        return new ResponseEntity<>(propiedadServicios, HttpStatus.OK);
    }

    @GetMapping("/{idPropiedad}/{idServicio}")
    public ResponseEntity<PropiedadServicio> getPropiedadServicioById(
            @PathVariable Integer idPropiedad,
            @PathVariable Integer idServicio) {
        PropiedadServicioId id = new PropiedadServicioId(idPropiedad, idServicio);
        return propiedadServicioService.getPropiedadServicioById(id)
                .map(propiedadServicio -> new ResponseEntity<>(propiedadServicio, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<PropiedadServicio> createPropiedadServicio(@RequestBody PropiedadServicio propiedadServicio) {
        PropiedadServicio newPropiedadServicio = propiedadServicioService.savePropiedadServicio(propiedadServicio);
        return new ResponseEntity<>(newPropiedadServicio, HttpStatus.CREATED);
    }

    @PutMapping("/{idPropiedad}/{idServicio}")
    public ResponseEntity<PropiedadServicio> updatePropiedadServicio(
            @PathVariable Integer idPropiedad,
            @PathVariable Integer idServicio,
            @RequestBody PropiedadServicio propiedadServicioDetails) {
        try {
            PropiedadServicioId id = new PropiedadServicioId(idPropiedad, idServicio);
            PropiedadServicio updatedPropiedadServicio = propiedadServicioService.updatePropiedadServicio(id, propiedadServicioDetails);
            return new ResponseEntity<>(updatedPropiedadServicio, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{idPropiedad}/{idServicio}")
    public ResponseEntity<HttpStatus> deletePropiedadServicio(
            @PathVariable Integer idPropiedad,
            @PathVariable Integer idServicio) {
        try {
            PropiedadServicioId id = new PropiedadServicioId(idPropiedad, idServicio);
            propiedadServicioService.deletePropiedadServicio(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
