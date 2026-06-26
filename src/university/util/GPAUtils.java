package university.util;

import university.entities.Enrollment;

import java.util.List;

public class GPAUtils {

    public static double calculateGPA(
            List<Enrollment> enrollments) {

        if (enrollments.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (Enrollment enrollment : enrollments) {

            total += enrollment
                    .getGrade()
                    .getPoints();
        }

        return total / enrollments.size();
    }
}
