package com.ej1_estudianteprogramacion.estudianteProgramacion.service;

import com.ej1_estudianteprogramacion.estudianteProgramacion.model.Tema;
import com.ej1_estudianteprogramacion.estudianteProgramacion.repository.ITemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemaService implements ITemaService {
    @Autowired
    private ITemaRepository temaRepo;

    @Override
    public void saveTema(Tema tema) {
        temaRepo.save(tema);
    }

    @Override
    public Tema getTemaById(Long id) {
        return temaRepo.findById(id).orElse(null);
    }

    @Override
    public List<Tema> getTemas() {
        return temaRepo.findAll();
    }

    @Override
    public Tema updateTema(Tema tema) {
        this.saveTema(tema);
        return this.getTemaById(tema.getId_tema());
    }

    @Override
    public void deleteTema(Long id) {
        temaRepo.deleteById(id);
    }

}
