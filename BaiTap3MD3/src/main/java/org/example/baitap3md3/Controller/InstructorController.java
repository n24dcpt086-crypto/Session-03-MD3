package org.example.baitap3md3.Controller;

import org.example.baitap3md3.Model.Instructor;
import org.example.baitap3md3.Service.InstructorService;
import org.example.baitap3md3.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {
    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAll() {
        List<Instructor> list = instructorService.getAllInstructors();
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Lấy danh sách instructor thành công", list)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getById(@PathVariable Long id) {
        return instructorService.getInstructorById(id)
                .map(i -> ResponseEntity.ok(
                        new ApiResponse<>(true, "Lấy instructor thành công", i)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiResponse<>(false, "Không tìm thấy instructor với id: " + id, null)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> create(@RequestBody Instructor instructor) {
        if (instructor.getName() == null || instructor.getName().isBlank()) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(false, "Tên instructor không được để trống", null));
        }
        Instructor created = instructorService.createInstructor(instructor);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(true, "Tạo instructor thành công", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> update(@PathVariable Long id,
                                                          @RequestBody Instructor instructor) {
        return instructorService.updateInstructor(id, instructor)
                .map(updated -> ResponseEntity.ok(
                        new ApiResponse<>(true, "Cập nhật instructor thành công", updated)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiResponse<>(false, "Không tìm thấy instructor với id: " + id, null)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> delete(@PathVariable Long id) {
        return instructorService.deleteInstructorById(id)
                .map(deleted -> ResponseEntity.ok(
                        new ApiResponse<>(true, "Xoá instructor thành công", deleted)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiResponse<>(false, "Không tìm thấy instructor với id: " + id, null)));
    }
}
