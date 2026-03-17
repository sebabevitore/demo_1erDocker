package com.ej1_estudianteprogramacion.estudianteProgramacion.model;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Getter @Service
@Entity
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id_curso;
    private String nombre;
    private String modalidad;
    private Date fecha_finalizacion;
    @OneToMany
    private List<Tema> lista_temas;


}
