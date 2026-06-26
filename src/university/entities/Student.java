package university.entities;

import university.enums.StudentStatus;

public class Student extends Person {
    private StudentStatus status;
    private double baseTuitionFee;

    public Student(int id, String name, StudentStatus status, double baseTuitionFee) {
        super(id, name); // Тільки 2 параметри під Person!
        this.status = status;
        this.baseTuitionFee = baseTuitionFee;
    }

    public StudentStatus getStatus() { return status; }
    public void setStatus(StudentStatus status) { this.status = status; }

    public double getBaseTuitionFee() { return baseTuitionFee; }
    public void setBaseTuitionFee(double baseTuitionFee) { this.baseTuitionFee = baseTuitionFee; }

    @Override
    public String toString() {
        return "ID: " + getId() + " | Name: " + getName() + " | Status: " + status + " | Fee: " + baseTuitionFee;
    }
}