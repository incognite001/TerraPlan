package com.arquitectura.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arquitectura.backend.Entities.AnalisisSolar;
import java.time.LocalDateTime;
import java.util.List;

public interface AnalisisSolarRepository extends JpaRepository<AnalisisSolar, Long> {
    List<AnalisisSolar> findByUbicacionIdAndFechaConsultaBetween(
            Long id,
            LocalDateTime inicio,
            LocalDateTime fin
    );
}
