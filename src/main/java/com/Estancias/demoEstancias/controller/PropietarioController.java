package com.Estancias.demoEstancias.controller;

import com.Estancias.demoEstancias.model.Propietario;
import com.Estancias.demoEstancias.service.PropietarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/propietarios")
public class PropietarioController {

    private final PropietarioService propietarioService;

    @Autowired
    public PropietarioController(PropietarioService propietarioService) {
        this.propietarioService = propietarioService;
    }

    @GetMapping
    public ResponseEntity<List<Propietario>> getAllPropietarios() {
        List<Propietario> propietarios = propietarioService.getAllPropietarios();
        return new ResponseEntity<>(propietarios, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Propietario> getPropietarioById(@PathVariable Integer id) {
        return propietarioService.getPropietarioById(id)
                .map(propietario -> new ResponseEntity<>(propietario, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Propietario> createPropietario(@RequestBody Propietario propietario) {
        Propietario newPropietario = propietarioService.savePropietario(propietario);
        return new ResponseEntity<>(newPropietario, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Propietario> updatePropietario(@PathVariable Integer id, @RequestBody Propietario propietarioDetails) {
        try {
            Propietario updatedPropietario = propietarioService.updatePropietario(id, propietarioDetails);
            return new ResponseEntity<>(updatedPropietario, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deletePropietario(@PathVariable Integer id) {
        try {
            propietarioService.deletePropietario(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
