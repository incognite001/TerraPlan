package com.arquitectura.backend.Controllers;

import com.arquitectura.backend.Dtos.ASolarDto;
import com.arquitectura.backend.Entities.AnalisisSolar;
import com.arquitectura.backend.Entities.Ubicacion;
import com.arquitectura.backend.Services.AnalisisSolarService;
import com.arquitectura.backend.Services.UbicacionService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/solar")
public class AnalisisSolarController {

    private final AnalisisSolarService analisisSolarService;
    private final UbicacionService ubicacionservice;

    public AnalisisSolarController(AnalisisSolarService analisisSolarService, UbicacionService ubicacionservice) {
        this.analisisSolarService = analisisSolarService;
        this.ubicacionservice = ubicacionservice;
    }

    @GetMapping
    public List<AnalisisSolar> listar() {
        return analisisSolarService.listar();
    }

    @PostMapping
    public AnalisisSolar guardar(@RequestBody AnalisisSolar anlsolar) {
        return analisisSolarService.guardar(anlsolar);
    }

    @GetMapping("/{id}")
    public AnalisisSolar buscar(@PathVariable Long id) {
        return analisisSolarService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public AnalisisSolar actualizar(@PathVariable Long id, @RequestBody AnalisisSolar anlsolar) {
        anlsolar.setId(id);
        return analisisSolarService.guardar(anlsolar);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        analisisSolarService.eliminar(id);
    }

    @GetMapping("/analizar")
    public ASolarDto analizarSolar(
            @RequestParam Long ubicacionId,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime inicio,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime fin
    ) throws Exception {

        Ubicacion ubicacion =
                ubicacionservice.buscarPorId(ubicacionId);

        if (ubicacion == null) {
            throw new RuntimeException("Ubicación no encontrada");
        }

        return analisisSolarService.analisisSolar(
                ubicacion,
                inicio,
                fin
        );
    }
}
