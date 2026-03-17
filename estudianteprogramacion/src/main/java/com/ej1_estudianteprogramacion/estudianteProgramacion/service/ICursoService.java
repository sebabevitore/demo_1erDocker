package com.ej1_estudianteprogramacion.estudianteProgramacion.service;

import com.ej1_estudianteprogramacion.estudianteProgramacion.model.Curso;
import com.ej1_estudianteprogramacion.estudianteProgramacion.model.CursoTemaDTO;

import java.util.List;

public interface ICursoService {

    //CRUD
    // alta CURSO
    public void saveCurso(Curso curso);

    // read CURSO
    public Curso getCursoById(Long id);

    // traer cursos
    public List<Curso> getCursos();

    // editar cursos
    public Curso updateCurso(Curso curso);

    // borrar curso
    public void deleteCurso(Long id);

    //traer temas
    public CursoTemaDTO temasPorCurso(Long id);

    // traer cursos por palabra
    public List<Curso> cursosPorPalabra(String palabra);


}
