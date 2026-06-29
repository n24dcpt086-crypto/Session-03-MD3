package org.example.baitap3md3.Controller;

import org.example.baitap3md3.Model.Enrollment;
import org.example.baitap3md3.Service.EnrollmentService;
import org.example.baitap3md3.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollment>>> getAll() {
        List<Enrollment> list = enrollmentService.getAllEnrollments();
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Lấy danh sách enrollment thành công", list)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> getById(@PathVariable Long id) {
        return enrollmentService.getEnrollmentById(id)
                .map(e -> ResponseEntity.ok(
                        new ApiResponse<>(true, "Lấy enrollment thành công", e)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiResponse<>(false, "Không tìm thấy enrollment với id: " + id, null)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Enrollment>> create(@RequestBody Enrollment enrollment) {
        if (enrollment.getCourseId() == null || enrollment.getStudentName() == null
                || enrollment.getStudentName().isBlank()) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(false, "courseId và studentName không được để trống", null));
        }
        Enrollment created = enrollmentService.createEnrollment(enrollment);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(true, "Tạo enrollment thành công", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> update(@PathVariable Long id,
                                                          @RequestBody Enrollment enrollment) {
        return enrollmentService.updateEnrollment(id, enrollment)
                .map(updated -> ResponseEntity.ok(
                        new ApiResponse<>(true, "Cập nhật enrollment thành công", updated)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiResponse<>(false, "Không tìm thấy enrollment với id: " + id, null)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> delete(@PathVariable Long id) {
        return enrollmentService.deleteEnrollmentById(id)
                .map(deleted -> ResponseEntity.ok(
                        new ApiResponse<>(true, "Xoá enrollment thành công", deleted)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiResponse<>(false, "Không tìm thấy enrollment với id: " + id, null)));
    }
}
