package university.services;

import university.entities.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private List<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public void deleteCourse(int id) {

        courses.removeIf(
                course -> course.getId() == id
        );
    }
}
