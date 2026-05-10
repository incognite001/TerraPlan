package com.arquitectura.backend.Services;

import com.arquitectura.backend.Entities.Ubicacion;
import com.arquitectura.backend.Repository.UbicacionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UbicacionService extends GenericService<Ubicacion, Long> {

    private final UbicacionRepository ubicacionRepository;

    public UbicacionService(UbicacionRepository ubicacionRepository) {
        super(ubicacionRepository);
        this.ubicacionRepository = ubicacionRepository;
    }
    public List<Ubicacion> listarPorUsuario(Long usuarioId) {
        return ubicacionRepository.findByUsuarioId(usuarioId);
    }
}