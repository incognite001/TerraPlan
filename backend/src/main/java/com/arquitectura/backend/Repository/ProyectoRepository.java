package com.arquitectura.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arquitectura.backend.Entities.Proyecto;
public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
}
