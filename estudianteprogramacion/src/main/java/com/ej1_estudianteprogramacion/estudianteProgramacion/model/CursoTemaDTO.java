package com.ej1_estudianteprogramacion.estudianteProgramacion.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class CursoTemaDTO {
    private String nombreCurso;
    private List<Tema> temas;

    public CursoTemaDTO() {
    }

    public CursoTemaDTO(String nombreCurso, List<Tema> temas) {
        this.nombreCurso = nombreCurso;
        this.temas = temas;
    }
}
