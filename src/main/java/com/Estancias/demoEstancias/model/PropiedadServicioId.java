package com.Estancias.demoEstancias.model;

import java.io.Serializable;
import java.util.Objects;

public class PropiedadServicioId implements Serializable {

    private Integer propiedad;
    private Integer servicio;

    // Constructor vacío
    public PropiedadServicioId() {
    }

    public PropiedadServicioId(Integer propiedad, Integer servicio) {
        this.propiedad = propiedad;
        this.servicio = servicio;
    }

    // Getters, Setters, equals, y hashCode
    public Integer getPropiedad() {
        return propiedad;
    }

    public void setPropiedad(Integer propiedad) {
        this.propiedad = propiedad;
    }

    public Integer getServicio() {
        return servicio;
    }

    public void setServicio(Integer servicio) {
        this.servicio = servicio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PropiedadServicioId that = (PropiedadServicioId) o;
        return Objects.equals(propiedad, that.propiedad) &&
               Objects.equals(servicio, that.servicio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(propiedad, servicio);
    }
}
