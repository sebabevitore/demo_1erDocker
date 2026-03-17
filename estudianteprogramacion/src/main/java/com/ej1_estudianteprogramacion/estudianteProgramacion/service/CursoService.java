package com.ej1_estudianteprogramacion.estudianteProgramacion.service;

import com.ej1_estudianteprogramacion.estudianteProgramacion.model.Curso;
import com.ej1_estudianteprogramacion.estudianteProgramacion.model.CursoTemaDTO;
import com.ej1_estudianteprogramacion.estudianteProgramacion.model.Tema;
import com.ej1_estudianteprogramacion.estudianteProgramacion.repository.ICursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CursoService implements ICursoService {
    @Autowired
    private ICursoRepository cursoRepo;

    @Override
    public void saveCurso(Curso curso) {
        this.cursoRepo.save(curso);
    }

    @Override
    public Curso getCursoById(Long id) {
        return cursoRepo.findById(id).orElse(null);
    }

    @Override
    public List<Curso> getCursos() {
        return cursoRepo.findAll();
    }

    @Override
    public Curso updateCurso(Curso curso) {
        this.saveCurso(curso);
        return this.getCursoById(curso.getId_curso());
    }

    @Override
    public void deleteCurso(Long id) {
        cursoRepo.deleteById(id);
    }

    @Override
    public CursoTemaDTO temasPorCurso(Long id) {
        Curso curso = this.getCursoById(id);
        List<Tema> temas = curso.getLista_temas();

        CursoTemaDTO dtoCursoTema = new CursoTemaDTO();
        dtoCursoTema.setTemas(temas);
        dtoCursoTema.setNombreCurso(curso.getNombre());
        return dtoCursoTema;
    }

    @Override
    public List<Curso> cursosPorPalabra (String palabra) {
        List<Curso> cursos = this.getCursos();
        List<Curso> cursosFiltrados = new ArrayList<>();

        for (Curso curso : cursos) {
            if(curso.getNombre().toLowerCase().contains(palabra.toLowerCase())){
                cursosFiltrados.add(curso);
            }
        }
        return cursosFiltrados;
    }




}
