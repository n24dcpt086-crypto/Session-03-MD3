package org.example.baitap3md3.Controller;

import org.example.baitap3md3.Model.Course;
import org.example.baitap3md3.Service.CourseService;
import org.example.baitap3md3.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAll() {
        List<Course> list = courseService.getAllCourses();
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Lấy danh sách course thành công", list)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getById(@PathVariable Long id) {
        return courseService.getCourseById(id)
                .map(c -> ResponseEntity.ok(
                        new ApiResponse<>(true, "Lấy course thành công", c)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiResponse<>(false, "Không tìm thấy course với id: " + id, null)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> create(@RequestBody Course course) {
        if (course.getTitle() == null || course.getTitle().isBlank()) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(false, "Tiêu đề course không được để trống", null));
        }
        Course created = courseService.createCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(true, "Tạo course thành công", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> update(@PathVariable Long id,
                                                      @RequestBody Course course) {
        return courseService.updateCourse(id, course)
                .map(updated -> ResponseEntity.ok(
                        new ApiResponse<>(true, "Cập nhật course thành công", updated)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiResponse<>(false, "Không tìm thấy course với id: " + id, null)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> delete(@PathVariable Long id) {
        return courseService.deleteCourseById(id)
                .map(deleted -> ResponseEntity.ok(
                        new ApiResponse<>(true, "Xoá course thành công", deleted)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiResponse<>(false, "Không tìm thấy course với id: " + id, null)));
    }
}
