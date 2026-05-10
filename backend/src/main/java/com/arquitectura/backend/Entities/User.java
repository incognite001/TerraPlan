package com.arquitectura.backend.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity @Table(name="usuario")@Data @NoArgsConstructor @AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String apellido;
    @Column(unique = true)
    private String correo;
    private String password;

    @OneToMany(mappedBy = "usuario")
    private List<Proyecto> proyectos;
}
