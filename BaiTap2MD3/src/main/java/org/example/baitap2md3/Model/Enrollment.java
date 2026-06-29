package org.example.baitap2md3.Model;

public class Enrollment {
    private Long id;
    private Long courseId;
    private String studentName;
    private String status; // e.g. ACTIVE, COMPLETED, DROPPED

    public Enrollment() {}

    public Enrollment(Long id, Long courseId, String studentName, String status) {
        this.id = id;
        this.courseId = courseId;
        this.studentName = studentName;
        this.status = status;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getCourseId() {
        return courseId;
    }
    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
