package com.arquitectura.backend.Services;

import com.arquitectura.backend.Entities.Recomendacion;
import com.arquitectura.backend.Repository.RecomendacionRepository;
import org.springframework.stereotype.Service;

@Service
public class RecomendacionService extends GenericService<Recomendacion, Long> {

    public RecomendacionService(RecomendacionRepository repository) {
        super(repository);
    }
}
