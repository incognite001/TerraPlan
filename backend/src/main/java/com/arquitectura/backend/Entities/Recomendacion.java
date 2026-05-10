package com.arquitectura.backend.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name = "recomendacion") @Data @NoArgsConstructor @AllArgsConstructor
public class Recomendacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipoMaterial;
    private String orientacion;
    private String tipoTecho;
    private String ventilacion;
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "id_proyecto")
    @JsonIgnore
    private Proyecto proyecto;
}
