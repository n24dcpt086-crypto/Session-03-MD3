package org.example.baitap1md3.Repository;

import org.example.baitap1md3.Model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {
    private List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course(1, "Java Spring Boot", "active",   1));
        courses.add(new Course(2, "React Frontend",   "inactive", 2));
    }

    public List<Course> findAll() { return courses; }
}
