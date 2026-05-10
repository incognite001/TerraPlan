package com.arquitectura.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arquitectura.backend.Entities.Ubicacion;
public interface UbicacionRepository extends JpaRepository<Ubicacion, Long> {
}
