package org.example.baitap1md3.Repository;

import org.example.baitap1md3.Model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {
    private List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(new Instructor(1, "Nguyen Van A", "vana@gmail.com"));
        instructors.add(new Instructor(2, "Tran Thi B",   "thib@gmail.com"));
    }

    public List<Instructor> findAll() { return instructors; }
}
