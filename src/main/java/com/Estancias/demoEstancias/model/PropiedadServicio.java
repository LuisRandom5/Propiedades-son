package com.Estancias.demoEstancias.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "PROPIEDAD_SERVICIOS")
@IdClass(PropiedadServicioId.class)
public class PropiedadServicio {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_propiedad")
    private Propiedad propiedad;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_servicio")
    private Servicio servicio;

    @Column(name = "incluido_precio_base")
    private boolean incluidoPrecioBase;

    @Column(name = "costo_adicional", precision = 10, scale = 2)
    private BigDecimal costoAdicional;

    // Constructor vacío
    public PropiedadServicio() {
    }

    // Getters y Setters
    public Propiedad getPropiedad() {
        return propiedad;
    }

    public void setPropiedad(Propiedad propiedad) {
        this.propiedad = propiedad;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public boolean isIncluidoPrecioBase() {
        return incluidoPrecioBase;
    }

    public void setIncluidoPrecioBase(boolean incluidoPrecioBase) {
        this.incluidoPrecioBase = incluidoPrecioBase;
    }

    public BigDecimal getCostoAdicional() {
        return costoAdicional;
    }

    public void setCostoAdicional(BigDecimal costoAdicional) {
        this.costoAdicional = costoAdicional;
    }
}
