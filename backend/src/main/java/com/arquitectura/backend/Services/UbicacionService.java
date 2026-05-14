package com.arquitectura.backend.Services;
import com.arquitectura.backend.Dtos.ClimaDto;
import com.arquitectura.backend.Entities.Ubicacion;
import com.arquitectura.backend.Repository.UbicacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.arquitectura.backend.Services.ClimaService;

import java.util.List;

@Service
public class UbicacionService extends GenericService<Ubicacion, Long> {

    private final UbicacionRepository repository;
    private final RestTemplate restTemplate;
    private final ClimaService climaService;

    public UbicacionService(UbicacionRepository repository, RestTemplate restTemplate, ClimaService climaService) {
        super(repository);
        this.restTemplate = restTemplate;
        this.repository=repository;
        this.climaService = climaService;
    }
    public List<Ubicacion> listarPorUsuario(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId);
    }

    public Ubicacion guardarpais(Ubicacion ubicacion) throws Exception{

        Ubicacion ubicacionGuardada = repository.save(ubicacion);

        ClimaDto dto = climaService.obtenerClima(ubicacionGuardada);

        ubicacionGuardada.setPais(dto.getPais());
        ubicacionGuardada.setCiudad(dto.getCiudad());

        return repository.save(ubicacionGuardada);

    }
}