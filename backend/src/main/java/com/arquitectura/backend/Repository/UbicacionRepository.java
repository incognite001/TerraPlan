package com.arquitectura.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arquitectura.backend.Entities.Ubicacion;
import java.util.List;
public interface UbicacionRepository extends JpaRepository<Ubicacion, Long> {
    List<Ubicacion> findByUsuarioId(Long usuarioId);
}
