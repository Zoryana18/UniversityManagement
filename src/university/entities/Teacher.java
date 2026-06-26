package university.entities;

import university.enums.TeacherPosition;
import university.interfaces.Payable;

public class Teacher extends Person implements Payable {
    private TeacherPosition position;
    private double baseSalary;

    public Teacher(int id, String name, TeacherPosition position, double baseSalary) {
        super(id, name);
        this.position = position;
        this.baseSalary = baseSalary;
    }

    public TeacherPosition getPosition() { return position; }
    public void setPosition(TeacherPosition position) { this.position = position; }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    @Override
    public double calculateSalary() {
        if (position == null) {
            return baseSalary;
        }
        switch (position) {
            case PROFESSOR:
                return baseSalary * 1.5;
            case ASSOCIATE_PROFESSOR:
                return baseSalary * 1.2;
            case LECTURER:
            default:
                return baseSalary;
        }
    }

    @Override
    public String toString() {
        return "ID: " + getId() + " | Викладач: " + getName() + " | Посада: " + position + " | Зарплата: " + calculateSalary() + " грн";
    }
}