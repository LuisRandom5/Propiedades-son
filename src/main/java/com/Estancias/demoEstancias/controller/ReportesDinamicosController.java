package com.Estancias.demoEstancias.controller;

import com.Estancias.demoEstancias.model.ReportesDinamicos;
import com.Estancias.demoEstancias.service.ReportesDinamicosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reportes-dinamicos")
public class ReportesDinamicosController {

    private final ReportesDinamicosService reportesDinamicosService;

    @Autowired
    public ReportesDinamicosController(ReportesDinamicosService reportesDinamicosService) {
        this.reportesDinamicosService = reportesDinamicosService;
    }

    @GetMapping
    public ResponseEntity<List<ReportesDinamicos>> getAllReportesDinamicos() {
        List<ReportesDinamicos> reportes = reportesDinamicosService.getAllReportesDinamicos();
        return new ResponseEntity<>(reportes, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReportesDinamicos> getReportesDinamicosById(@PathVariable Integer id) {
        return reportesDinamicosService.getReportesDinamicosById(id)
                .map(reporte -> new ResponseEntity<>(reporte, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<ReportesDinamicos> createReportesDinamicos(@RequestBody ReportesDinamicos reporte) {
        ReportesDinamicos newReporte = reportesDinamicosService.saveReportesDinamicos(reporte);
        return new ResponseEntity<>(newReporte, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReportesDinamicos> updateReportesDinamicos(@PathVariable Integer id, @RequestBody ReportesDinamicos reporteDetails) {
        try {
            ReportesDinamicos updatedReporte = reportesDinamicosService.updateReportesDinamicos(id, reporteDetails);
            return new ResponseEntity<>(updatedReporte, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteReportesDinamicos(@PathVariable Integer id) {
        try {
            reportesDinamicosService.deleteReportesDinamicos(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
