package com.example.academia_jedi.repositories;

import com.example.academia_jedi.entities.Padawan;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PadawanRepository {
    List<Padawan> findAll();
    Optional<Padawan> findById(UUID id);
    Padawan save(Padawan p);
    void deleteById(UUID id);
}
