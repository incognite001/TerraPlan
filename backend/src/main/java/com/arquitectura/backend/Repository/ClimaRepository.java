package com.arquitectura.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arquitectura.backend.Entities.Clima;

import java.time.LocalDateTime;
import java.util.List;

public interface ClimaRepository extends JpaRepository<Clima, Long> {
    List<Clima> findByUbicacionIdAndFechaConsultaBetween(
            Long id,
            LocalDateTime inicio,
            LocalDateTime fin
    );
}
