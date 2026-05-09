package com.arquitectura.backend.Services;

import com.arquitectura.backend.Entities.Proyecto;
import com.arquitectura.backend.Repository.ProyectoRepository;
import org.springframework.stereotype.Service;

@Service
public class ProyectoService extends GenericService<Proyecto, Long> {

    public ProyectoService(ProyectoRepository repository) {
        super(repository);
    }
}
