package com.example.academia_jedi.repositories;

import com.example.academia_jedi.entities.Maestro;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MaestroRepository {
    List<Maestro> findAll();
    Optional<Maestro> findById(UUID id);
    Maestro save(Maestro m);
    void deleteById(UUID id);
}
