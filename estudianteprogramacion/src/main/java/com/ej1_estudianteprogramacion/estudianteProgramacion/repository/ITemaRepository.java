package com.ej1_estudianteprogramacion.estudianteProgramacion.repository;

import com.ej1_estudianteprogramacion.estudianteProgramacion.model.Tema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITemaRepository extends JpaRepository<Tema, Long> {
}
