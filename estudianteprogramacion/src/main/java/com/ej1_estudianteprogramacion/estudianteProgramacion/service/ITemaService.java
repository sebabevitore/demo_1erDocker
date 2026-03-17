package com.ej1_estudianteprogramacion.estudianteProgramacion.service;



import com.ej1_estudianteprogramacion.estudianteProgramacion.model.Tema;

import java.util.List;

public interface ITemaService {


    //CRUD
    // alta
    public void saveTema(Tema tema);

    // read
    public Tema getTemaById(Long id);

    // traer
    public List<Tema> getTemas();

    // editar
    public Tema updateTema(Tema tema);

    // borrar
    public void deleteTema(Long id);


}
