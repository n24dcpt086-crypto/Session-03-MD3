package org.example.baitap2md3.Repository;

import org.example.baitap2md3.Model.Course;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CourseRepository {
    private final Map<Long, Course> store = new HashMap<>();
    private long idCounter = 1;

    public List<Course> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Course> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Course create(Course course) {
        course.setId(idCounter++);
        store.put(course.getId(), course);
        return course;
    }

    public Optional<Course> update(Long id, Course updated) {
        if (!store.containsKey(id)) return Optional.empty();
        updated.setId(id);
        store.put(id, updated);
        return Optional.of(updated);
    }

    public Optional<Course> deleteById(Long id) {
        Course removed = store.remove(id);
        return Optional.ofNullable(removed);
    }
}
