package com.arquitectura.backend.Services;

import com.arquitectura.backend.Dtos.ASolarDto;
import com.arquitectura.backend.Entities.AnalisisSolar;
import com.arquitectura.backend.Entities.Ubicacion;
import com.arquitectura.backend.Repository.AnalisisSolarRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;

@Service
public class AnalisisSolarService extends GenericService<AnalisisSolar, Long> {

    private final AnalisisSolarRepository repository;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    @Value("${nasa.api.url}")
    private String nasaApiUrl;

    public AnalisisSolarService(
            AnalisisSolarRepository repository,
            RestTemplate restTemplate,
            ObjectMapper objectMapper
    ) {
        super(repository);
        this.repository = repository;
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    public ASolarDto analisisSolar(
            Ubicacion ubicacion,
            LocalDateTime inicio,
            LocalDateTime fin
    ) throws Exception {

        // Validaciones básicas
        if (ubicacion == null) {
            throw new RuntimeException("La ubicación no puede ser nula");
        }

        if (inicio == null || fin == null) {
            throw new RuntimeException("Las fechas no pueden ser nulas");
        }

        if (inicio.isAfter(fin)) {
            throw new RuntimeException("La fecha de inicio no puede ser mayor a la fecha final");
        }

        double lat = ubicacion.getLatitud();
        double lon = ubicacion.getLongitud();

        // Formato de fechas requerido por NASA
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd");

        String fechaInicio = inicio.format(formatter);
        String fechaFin = fin.format(formatter);

        // Construcción de URL
        String url =
                nasaApiUrl
                        + "/temporal/daily/point"
                        + "?parameters=ALLSKY_SFC_SW_DWN"
                        + "&community=RE"
                        + "&longitude=" + lon
                        + "&latitude=" + lat
                        + "&start=" + fechaInicio
                        + "&end=" + fechaFin
                        + "&format=JSON";

        try {

            // Consumo de API NASA
            String json =
                    restTemplate.getForObject(
                            url,
                            String.class
                    );

            if (json == null || json.isEmpty()) {
                throw new RuntimeException("NASA no devolvió datos");
            }

            // Conversión JSON
            JsonNode root =
                    objectMapper.readTree(json);

            JsonNode radiacionPromedio =
                    root.path("properties")
                            .path("parameter")
                            .path("ALLSKY_SFC_SW_DWN");

            // Validar si existen datos
            if (radiacionPromedio.isMissingNode()) {
                throw new RuntimeException("No se encontraron datos de radiación");
            }

            double suma = 0;
            int cantidad = 0;

            Iterator<String> fechas =
                    radiacionPromedio.fieldNames();

            while (fechas.hasNext()) {

                String fecha = fechas.next();

                double valor =
                        radiacionPromedio
                                .path(fecha)
                                .asDouble();

                suma += valor;
                cantidad++;
            }

            // Validación división entre cero
            if (cantidad == 0) {
                throw new RuntimeException("No existen datos suficientes");
            }

            double promedioRadiacion =
                    suma / cantidad;

            // Clasificación del potencial solar
            String potencial;

            if (promedioRadiacion < 3) {
                potencial = "Bajo";
            }
            else if (promedioRadiacion < 4.5) {
                potencial = "Medio";
            }
            else if (promedioRadiacion < 6) {
                potencial = "Alto";
            }
            else {
                potencial = "Muy Alto";
            }

            // Orientación ideal según hemisferio
            String orientacion;

            if (lat < 0) {
                orientacion = "Norte";
            } else {
                orientacion = "Sur";
            }

            // Creación DTO
            ASolarDto dto =
                    new ASolarDto();

            dto.setRadiacion(promedioRadiacion);

            // Aproximación de horas solares pico
            dto.setHorassol(promedioRadiacion);

            dto.setOrientacionIdeal(orientacion);

            dto.setPotencial(potencial);

            return dto;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error al realizar el análisis solar: "
                            + e.getMessage()
            );
        }
    }
}