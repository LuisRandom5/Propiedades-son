package com.Estancias.demoEstancias.controller;

import com.Estancias.demoEstancias.model.Propiedad;
import com.Estancias.demoEstancias.service.PropiedadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/propiedades")
public class PropiedadController {

    private final PropiedadService propiedadService;

    @Autowired
    public PropiedadController(PropiedadService propiedadService) {
        this.propiedadService = propiedadService;
    }

    @GetMapping
    public ResponseEntity<List<Propiedad>> getAllPropiedades() {
        List<Propiedad> propiedades = propiedadService.getAllPropiedades();
        return new ResponseEntity<>(propiedades, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Propiedad> getPropiedadById(@PathVariable Integer id) {
        return propiedadService.getPropiedadById(id)
                .map(propiedad -> new ResponseEntity<>(propiedad, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Propiedad> createPropiedad(@RequestBody Propiedad propiedad) {
        Propiedad newPropiedad = propiedadService.savePropiedad(propiedad);
        return new ResponseEntity<>(newPropiedad, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Propiedad> updatePropiedad(@PathVariable Integer id, @RequestBody Propiedad propiedadDetails) {
        try {
            Propiedad updatedPropiedad = propiedadService.updatePropiedad(id, propiedadDetails);
            return new ResponseEntity<>(updatedPropiedad, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deletePropiedad(@PathVariable Integer id) {
        try {
            propiedadService.deletePropiedad(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
