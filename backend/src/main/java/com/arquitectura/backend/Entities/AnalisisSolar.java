package com.arquitectura.backend.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity @Table(name = "analisisSolar") @Data @NoArgsConstructor @AllArgsConstructor
public class AnalisisSolar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double radiacion;
    private String orientacionIdeal;
    private double horassol;
    private LocalDateTime fechaConsulta;

    @OneToOne
    @JoinColumn(name = "id_ubicacion")
    @JsonIgnore
    private Ubicacion ubicacion;
}
