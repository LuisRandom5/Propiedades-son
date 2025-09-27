package com.Estancias.demoEstancias.service;

import com.Estancias.demoEstancias.model.ReportesDinamicos;
import com.Estancias.demoEstancias.repository.ReportesDinamicosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReportesDinamicosService {

    private final ReportesDinamicosRepository reportesDinamicosRepository;

    @Autowired
    public ReportesDinamicosService(ReportesDinamicosRepository reportesDinamicosRepository) {
        this.reportesDinamicosRepository = reportesDinamicosRepository;
    }

    public List<ReportesDinamicos> getAllReportesDinamicos() {
        return reportesDinamicosRepository.findAll();
    }

    public Optional<ReportesDinamicos> getReportesDinamicosById(Integer id) {
        return reportesDinamicosRepository.findById(id);
    }

    public ReportesDinamicos saveReportesDinamicos(ReportesDinamicos reporte) {
        return reportesDinamicosRepository.save(reporte);
    }

    public void deleteReportesDinamicos(Integer id) {
        reportesDinamicosRepository.deleteById(id);
    }

    public ReportesDinamicos updateReportesDinamicos(Integer id, ReportesDinamicos reporteDetails) {
        ReportesDinamicos reporte = reportesDinamicosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reporte Dinámico no encontrado con id: " + id));

        reporte.setTipoReporte(reporteDetails.getTipoReporte());
        reporte.setParametrosFiltros(reporteDetails.getParametrosFiltros());
        reporte.setDatosJson(reporteDetails.getDatosJson());
        reporte.setFormatoSalida(reporteDetails.getFormatoSalida());
        reporte.setIdUsuarioSolicitante(reporteDetails.getIdUsuarioSolicitante());
        reporte.setFechaGeneracion(reporteDetails.getFechaGeneracion());
        reporte.setFechaExpiracion(reporteDetails.getFechaExpiracion());
        reporte.setActivo(reporteDetails.getActivo());

        return reportesDinamicosRepository.save(reporte);
    }
}
