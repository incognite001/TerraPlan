package com.arquitectura.backend.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity @Table(name = "riesgonatural") @Data @NoArgsConstructor @AllArgsConstructor
public class RiesgoNatural {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tipo;
    private String nivel;
    private String descripcion;
    private LocalDateTime fechaConsulta;

    @ManyToOne
    @JoinColumn(name = "id_ubicacion")
    @JsonIgnore
    private Ubicacion ubicacion;
}
