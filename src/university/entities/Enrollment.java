package university.entities;

import university.enums.Grade;

public class Enrollment {

    private Student student;
    private Course course;
    private Grade grade;

    public Enrollment(Student student, Course course, Grade grade) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public Grade getGrade() {
        return grade;
    }
}
