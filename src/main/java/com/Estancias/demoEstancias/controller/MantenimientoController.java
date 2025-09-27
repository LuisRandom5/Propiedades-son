package com.Estancias.demoEstancias.controller;

import com.Estancias.demoEstancias.model.Mantenimiento;
import com.Estancias.demoEstancias.service.MantenimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mantenimientos")
public class MantenimientoController {

    private final MantenimientoService mantenimientoService;

    @Autowired
    public MantenimientoController(MantenimientoService mantenimientoService) {
        this.mantenimientoService = mantenimientoService;
    }

    @GetMapping
    public ResponseEntity<List<Mantenimiento>> getAllMantenimientos() {
        List<Mantenimiento> mantenimientos = mantenimientoService.getAllMantenimientos();
        return new ResponseEntity<>(mantenimientos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mantenimiento> getMantenimientoById(@PathVariable Integer id) {
        return mantenimientoService.getMantenimientoById(id)
                .map(mantenimiento -> new ResponseEntity<>(mantenimiento, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Mantenimiento> createMantenimiento(@RequestBody Mantenimiento mantenimiento) {
        Mantenimiento newMantenimiento = mantenimientoService.saveMantenimiento(mantenimiento);
        return new ResponseEntity<>(newMantenimiento, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mantenimiento> updateMantenimiento(@PathVariable Integer id, @RequestBody Mantenimiento mantenimientoDetails) {
        try {
            Mantenimiento updatedMantenimiento = mantenimientoService.updateMantenimiento(id, mantenimientoDetails);
            return new ResponseEntity<>(updatedMantenimiento, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteMantenimiento(@PathVariable Integer id) {
        try {
            mantenimientoService.deleteMantenimiento(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
