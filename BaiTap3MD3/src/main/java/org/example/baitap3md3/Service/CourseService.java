package org.example.baitap3md3.Service;

import org.example.baitap3md3.Model.Course;
import org.example.baitap3md3.Repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Course createCourse(Course course) {
        return courseRepository.create(course);
    }

    public Optional<Course> updateCourse(Long id, Course course) {
        return courseRepository.update(id, course);
    }

    public Optional<Course> deleteCourseById(Long id) {
        return courseRepository.deleteById(id);
    }
}
