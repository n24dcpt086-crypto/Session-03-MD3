package org.example.baitap2md3.Repository;

import org.example.baitap2md3.Model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class EnrollmentRepository {
    private final Map<Long, Enrollment> store = new HashMap<>();
    private long idCounter = 1;

    public List<Enrollment> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Enrollment> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Enrollment create(Enrollment enrollment) {
        enrollment.setId(idCounter++);
        store.put(enrollment.getId(), enrollment);
        return enrollment;
    }

    public Optional<Enrollment> update(Long id, Enrollment updated) {
        if (!store.containsKey(id)) return Optional.empty();
        updated.setId(id);
        store.put(id, updated);
        return Optional.of(updated);
    }

    public Optional<Enrollment> deleteById(Long id) {
        Enrollment removed = store.remove(id);
        return Optional.ofNullable(removed);
    }
}
