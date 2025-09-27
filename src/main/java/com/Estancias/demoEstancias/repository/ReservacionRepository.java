package com.Estancias.demoEstancias.repository;

import com.Estancias.demoEstancias.model.Reservacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservacionRepository extends JpaRepository<Reservacion, Integer> {
}
