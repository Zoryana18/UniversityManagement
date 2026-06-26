package university.services;

import university.entities.Enrollment;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private List<Enrollment> enrollments = new ArrayList<>();

    // CREATE
    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    // READ
    public List<Enrollment> getAllEnrollments() {
        return enrollments;
    }

    // DELETE
    public void deleteEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }
}