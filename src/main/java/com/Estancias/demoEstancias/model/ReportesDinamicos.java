package com.Estancias.demoEstancias.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "REPORTES_DINAMICOS")
public class ReportesDinamicos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reporte")
    private Integer id;

    @Column(name = "tipo_reporte")
    private String tipoReporte;

    @Lob
    @Column(name = "parametros_filtros")
    private String parametrosFiltros;

    @Lob
    @Column(name = "datos_json")
    private String datosJson;

    @Column(name = "formato_salida")
    private String formatoSalida;

    @Column(name = "id_usuario_solicitante")
    private Integer idUsuarioSolicitante;

    @Column(name = "fecha_generacion")
    private LocalDateTime fechaGeneracion;

    @Column(name = "fecha_expiracion")
    private LocalDateTime fechaExpiracion;

    @Column(name = "activo")
    private Boolean activo;

    // Constructor vacío
    public ReportesDinamicos() {
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public String getParametrosFiltros() {
        return parametrosFiltros;
    }

    public void setParametrosFiltros(String parametrosFiltros) {
        this.parametrosFiltros = parametrosFiltros;
    }

    public String getDatosJson() {
        return datosJson;
    }

    public void setDatosJson(String datosJson) {
        this.datosJson = datosJson;
    }

    public String getFormatoSalida() {
        return formatoSalida;
    }

    public void setFormatoSalida(String formatoSalida) {
        this.formatoSalida = formatoSalida;
    }

    public Integer getIdUsuarioSolicitante() {
        return idUsuarioSolicitante;
    }

    public void setIdUsuarioSolicitante(Integer idUsuarioSolicitante) {
        this.idUsuarioSolicitante = idUsuarioSolicitante;
    }

    public LocalDateTime getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(LocalDateTime fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public LocalDateTime getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(LocalDateTime fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}
