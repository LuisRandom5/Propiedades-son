package com.Estancias.demoEstancias.repository;

import com.Estancias.demoEstancias.model.ReportesDinamicos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReportesDinamicosRepository extends JpaRepository<ReportesDinamicos, Integer> {
}
