package com.arquitectura.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arquitectura.backend.Entities.Recomendacion;
public interface RecomendacionRepository extends JpaRepository<Recomendacion, Long> {
}
