package com.Estancias.demoEstancias.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "RESENAS")
public class Resena {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_resena")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_reservacion", nullable = false, unique = true) // Una reseña por reservación
    private Reservacion reservacion;

    @Column(name = "calificacion", nullable = false)
    private Integer calificacion;

    @Lob
    @Column(name = "comentario")
    private String comentario;

    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_resena")
    private Date fechaResena;

    @Column(name = "visible")
    private Boolean visible;

    // Constructor vacío
    public Resena() {
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Reservacion getReservacion() {
        return reservacion;
    }

    public void setReservacion(Reservacion reservacion) {
        this.reservacion = reservacion;
    }

    public Integer getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Integer calificacion) {
        this.calificacion = calificacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Date getFechaResena() {
        return fechaResena;
    }

    public void setFechaResena(Date fechaResena) {
        this.fechaResena = fechaResena;
    }

    public Boolean getVisible() {
        return visible;
    }

    public void setVisible(Boolean visible) {
        this.visible = visible;
    }
}
