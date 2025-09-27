package com.Estancias.demoEstancias.repository;

import com.Estancias.demoEstancias.model.PropiedadServicio;
import com.Estancias.demoEstancias.model.PropiedadServicioId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropiedadServicioRepository extends JpaRepository<PropiedadServicio, PropiedadServicioId> {
}
