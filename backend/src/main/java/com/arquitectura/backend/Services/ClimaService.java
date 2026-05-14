package com.arquitectura.backend.Services;

import com.arquitectura.backend.Dtos.ClimaDto;
import com.arquitectura.backend.Dtos.PromedioClimaDto;
import com.arquitectura.backend.Entities.Clima;
import com.arquitectura.backend.Entities.Ubicacion;
import com.arquitectura.backend.Repository.ClimaRepository;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClimaService extends GenericService<Clima, Long> {

    private final ClimaRepository repository;
    private final RestTemplate restTemplate;
    public ClimaService(ClimaRepository repository,RestTemplate restTemplate) {
        super(repository);
        this.restTemplate = restTemplate;
        this.repository=repository;
    }
    public ClimaDto obtenerClima(//y pais
            Ubicacion ubicacion)throws Exception{
        double lat=ubicacion.getLatitud();
        double lon=ubicacion.getLongitud();

        String url1 =
                "https://nominatim.openstreetmap.org/reverse?format=json&lat="
                        + lat
                        + "&lon="
                        + lon;

        HttpHeaders headers = new HttpHeaders();

        headers.set(
                "User-Agent",
                "TerraplanApp"
        );

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        ResponseEntity<String> response =
                restTemplate.exchange(
                        url1,
                        HttpMethod.GET,
                        entity,
                        String.class
                );

        String json1 = response.getBody();

        String apiKey ="001de4d3c93a58001a78bded01a9c544";

        String url =
                "https://api.openweathermap.org/data/2.5/weather"
                        + "?lat=" + lat
                        + "&lon=" + lon
                        + "&appid=" + apiKey
                        + "&lang=es" + "&units=metric";
        String json =
                restTemplate.getForObject(
                        url,
                        String.class
                );

        ObjectMapper mapper =
                new ObjectMapper();

        JsonNode root =
                mapper.readTree(json);

        JsonNode root1 =
                mapper.readTree(json1);


        ClimaDto dto =
                new ClimaDto();

        Clima clima = new Clima();

        dto.setEstado(
                root.path("weather")
                        .get(0)
                        .path("description")
                        .asText()
        );

        dto.setTemperatura(
                root.path("main")
                        .path("temp")
                        .asDouble()
        );

        dto.setHumedad(
                root.path("main")
                        .path("humidity")
                        .asDouble()
        );

        dto.setViento(
                root.path("wind")
                        .path("speed")
                        .asDouble()
        );
        dto.setPais(root1.path("address")
                .path("country")
                .asText()
        );
        dto.setCiudad(root1.path("address")
                .path("city")
                .asText()
        );
        clima.setEstado(
                root.path("weather")
                        .get(0)
                        .path("description")
                        .asText()
        );

        clima.setTemperatura(
                root.path("main")
                        .path("temp")
                        .asDouble()
        );

        clima.setHumedad(
                root.path("main")
                        .path("humidity")
                        .asDouble()
        );

        clima.setViento(
                root.path("wind")
                        .path("speed")
                        .asDouble()
        );

        clima.setUbicacion(ubicacion);

        clima.setFechaConsulta(LocalDateTime.now());

        repository.save(clima);
        return dto;
    }
    public PromedioClimaDto promedioClimaDto(Long ubicacionId, LocalDateTime inicio, LocalDateTime fin) {

        List<Clima> climas =
                repository.findByUbicacionIdAndFechaConsultaBetween(ubicacionId, inicio, fin);

        double temperatura = climas.stream().
                mapToDouble(Clima::getTemperatura).
                average().
                orElse(0);
        double humedad = climas.stream().
                mapToDouble(Clima::getHumedad).
                average().
                orElse(0);
        double viento = climas.stream().
                mapToDouble(Clima::getViento).
                average().
                orElse(0);

        PromedioClimaDto dto = new PromedioClimaDto();

        dto.setTemperaturaPromedio(temperatura);
        dto.setHumedadPromedio(humedad);
        dto.setVientoPromedio(viento);

        return dto;
    }

}
