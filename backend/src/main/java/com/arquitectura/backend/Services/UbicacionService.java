package com.arquitectura.backend.Services;

import com.arquitectura.backend.Entities.Ubicacion;
import com.arquitectura.backend.Repository.UbicacionRepository;
import org.springframework.stereotype.Service;

@Service
public class UbicacionService extends GenericService<Ubicacion, Long> {

    public UbicacionService(UbicacionRepository repository) {
        super(repository);
    }
}
