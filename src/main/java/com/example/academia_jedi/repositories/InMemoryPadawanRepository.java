package com.example.academia_jedi.repositories;

import com.example.academia_jedi.entities.Padawan;
import com.example.academia_jedi.entities.Rango;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryPadawanRepository implements PadawanRepository {
    private final Map<UUID, Padawan> data = new LinkedHashMap<>();

    @PostConstruct
    void seed() {
        Padawan p1 = Padawan.builder().id(UUID.randomUUID()).nombre("Ahsoka Tano").rango(Rango.INICIADO).nivel(1).build();
        Padawan p2 = Padawan.builder().id(UUID.randomUUID()).nombre("Ezra Bridger").rango(Rango.AVANZADO).nivel(3).build();
        Padawan p3 = Padawan.builder().id(UUID.randomUUID()).nombre("Cal Kestis").rango(Rango.INTERMEDIO).nivel(2).build();
        Padawan p4 = Padawan.builder().id(UUID.randomUUID()).nombre("Grogu").rango(Rango.INICIADO).nivel(1).build();
        List.of(p1, p2, p3, p4).forEach(p -> data.put(p.getId(), p));
    }

    @Override
    public List<Padawan> findAll() {
        return new ArrayList<>(data.values());
    }

    @Override
    public Optional<Padawan> findById(UUID id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public Padawan save(Padawan p) {
        if (p.getId() == null) {
            p.setId(UUID.randomUUID());
        }
        data.put(p.getId(), p);
        return p;
    }

    @Override
    public void deleteById(UUID id) {
        data.remove(id);
    }
}
