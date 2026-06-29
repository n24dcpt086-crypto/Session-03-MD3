package org.example.baitap1md3.Repository;

import org.example.baitap1md3.Model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {
    private List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(1, "Le Van C", 1));
        enrollments.add(new Enrollment(2, "Pham Thi D", 2));
    }

    public List<Enrollment> findAll() { return enrollments; }
}
