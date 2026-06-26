package university.services;

import java.util.ArrayList;
import java.util.List;
import university.entities.Teacher;

public class TeacherService {

    private List<Teacher> teachers = new ArrayList<>();

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public List<Teacher> getAllTeachers() {
        return teachers;
    }

    public void updateTeacher(int id, String newName) {
        for (Teacher teacher : teachers) {
            if (teacher.getId() == id) {
                teacher.setName(newName);
                break;
            }
        }
    }

    public boolean deleteTeacher(int id) {
        return teachers.removeIf(teacher -> teacher.getId() == id);
    }
}