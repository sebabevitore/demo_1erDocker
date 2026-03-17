package com.ej1_estudianteprogramacion.estudianteProgramacion.repository;


import com.ej1_estudianteprogramacion.estudianteProgramacion.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICursoRepository extends JpaRepository<Curso, Long> {

}
