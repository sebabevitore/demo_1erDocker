package com.ej1_estudianteprogramacion.estudianteProgramacion.controller;

import com.ej1_estudianteprogramacion.estudianteProgramacion.model.Tema;
import com.ej1_estudianteprogramacion.estudianteProgramacion.service.TemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TemaController {
    @Autowired
    private TemaService temaService;

    @GetMapping("tema/traer-todos")
    public List<Tema> getTemas() {
        return temaService.getTemas();
    }

    @GetMapping("tema/traer/{id}")
    public Tema getTemaById(@PathVariable Long id) {
        return temaService.getTemaById(id);
    }

    @PostMapping("tema/alta")
    public String saveTema(@RequestBody Tema tema) {
        temaService.saveTema(tema);
        return "Tema guardado correctamente";
    }

    @PostMapping("tema/modificar")
    public String modificarTema(@RequestBody Tema tema) {
        temaService.updateTema(tema);
        return "Tema Modificado correctamente";
    }

    @DeleteMapping("tema/eliminar/{id}")
    public String eliminarTema(@PathVariable Long id) {
        temaService.deleteTema(id);
        return "Tema eliminado correctamente";
    }




}
