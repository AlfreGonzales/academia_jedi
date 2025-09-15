package com.example.academia_jedi.repositories;

import com.example.academia_jedi.entities.Especialidad;
import com.example.academia_jedi.entities.Maestro;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryMaestroRepository implements MaestroRepository {
    private final Map<UUID, Maestro> data = new LinkedHashMap<>();

    @PostConstruct
    void seed() {
        Maestro m1 = Maestro.builder().id(UUID.randomUUID()).nombre("Obi-Wan Kenobi").especialidad(Especialidad.COMBATE).build();
        Maestro m2 = Maestro.builder().id(UUID.randomUUID()).nombre("Luke Skywalker").especialidad(Especialidad.FUERZA).build();
        List.of(m1, m2).forEach(m -> data.put(m.getId(), m));
    }

    @Override
    public List<Maestro> findAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public Optional<Maestro> findById(UUID id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public Maestro save(Maestro m) {
        if (m.getId() == null) {
            m.setId(UUID.randomUUID());
        }
        data.put(m.getId(), m);
        return m;
    }

    @Override
    public void deleteById(UUID id) {
        data.remove(id);
    }
}
