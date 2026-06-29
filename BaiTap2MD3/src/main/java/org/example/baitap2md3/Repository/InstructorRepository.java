package org.example.baitap2md3.Repository;

import org.example.baitap2md3.Model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InstructorRepository {
    private final Map<Long, Instructor> store = new HashMap<>();
    private long idCounter = 1;

    public List<Instructor> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Instructor> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Instructor create(Instructor instructor) {
        instructor.setId(idCounter++);
        store.put(instructor.getId(), instructor);
        return instructor;
    }

    public Optional<Instructor> update(Long id, Instructor updated) {
        if (!store.containsKey(id)) return Optional.empty();
        updated.setId(id);
        store.put(id, updated);
        return Optional.of(updated);
    }

    public Optional<Instructor> deleteById(Long id) {
        Instructor removed = store.remove(id);
        return Optional.ofNullable(removed);
    }
}
