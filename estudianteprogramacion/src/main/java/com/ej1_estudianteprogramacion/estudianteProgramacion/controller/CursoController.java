package com.ej1_estudianteprogramacion.estudianteProgramacion.controller;

import com.ej1_estudianteprogramacion.estudianteProgramacion.model.Curso;
import com.ej1_estudianteprogramacion.estudianteProgramacion.model.CursoTemaDTO;
import com.ej1_estudianteprogramacion.estudianteProgramacion.model.Tema;
import com.ej1_estudianteprogramacion.estudianteProgramacion.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CursoController {
    @Autowired
    private CursoService cursoService;

    @PostMapping("/cursos/alta")
    public String altaCurso(@RequestBody Curso curso) {
        cursoService.saveCurso(curso);
        return "CURSO " + curso.getNombre() + " exitosamente guardado";
    }

    @GetMapping("/cursos/traer-todos")
    public List<Curso> traerTodos() {
        return cursoService.getCursos();
    }

    @GetMapping("/cursos/traer/id/{id}")
    // @ResponseBody parece que ya esta implicita en springboot por usar rest controller.
    public Curso traerCurso(@PathVariable Long id) {
        return cursoService.getCursoById(id);
    }

    @PostMapping("/curso/modificar")
    public Curso updateCurso(@RequestBody Curso curso) {
        return cursoService.updateCurso(curso);
    }

    @DeleteMapping("/cursos/eliminar/{id}")
    public String deleteCurso(@PathVariable Long id) {
        String nombre = cursoService.getCursoById(id).getNombre();
        cursoService.deleteCurso(id);
        return "Curso "  + nombre + " exitosamente eliminado";
    }

    @GetMapping("/cursos/{id}/traer-temas")
    public CursoTemaDTO traerTemas(@PathVariable Long id) {
        return cursoService.temasPorCurso(id);
    }

    @GetMapping("cursos/buscar/{palabra}")
    public List<Curso> getCursosPalabra(@PathVariable String palabra) {
        return cursoService.cursosPorPalabra(palabra);
    }






}
