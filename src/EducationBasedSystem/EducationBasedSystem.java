package EducationBasedSystem;

import E_commerceBasedSystem.Product;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class EducationBasedSystem {

    private HashMap<Integer, Student> students = new HashMap<>();
    private HashMap<String, Course> courses = new HashMap<>();

    private final HashMap<Integer, HashSet<String>> enrollments = new HashMap<>();

    private HashMap<Integer, HashMap<String, Double>> grades = new HashMap<>();

    public void registerStudent(Student student) {
        students.put(student.getId(), student);
    }

    public void registerCourse(Course course) {
        courses.put(course.getCoursecode(), course);
    }

    public void enrollStudent(int studentId, String courseCode) {

        if (!students.containsKey(studentId)) {
            System.out.println("Student not found!");
            return;
        }

        if (!courses.containsKey(courseCode)) {
            System.out.println("Course not found!");
            return;
        }

        enrollments.putIfAbsent(studentId, new HashSet<>());

        if (enrollments.get(studentId).contains(courseCode)) {
            System.out.println("Duplicate enrollment not allowed!");
            return;
        }

        enrollments.get(studentId).add(courseCode);

        System.out.println("Enrollment successful.");
    }

    public void assignGrade(int studentId,
                            String courseCode,
                            double grade) {

        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade!");
            return;
        }

        if (!enrollments.containsKey(studentId)
                || !enrollments.get(studentId).contains(courseCode)) {

            System.out.println("Student not enrolled!");
            return;
        }

        grades.putIfAbsent(studentId,
                new HashMap<>());

        grades.get(studentId)
                .put(courseCode, grade);

        System.out.println("Grade assigned.");
    }

    public void showPerformance(int studentId) {

        if (!students.containsKey(studentId)) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\nStudent: "
                + students.get(studentId).getName());

        if (!grades.containsKey(studentId)) {
            System.out.println("No grades available.");
            return;
        }

        double total = 0;

        for (Map.Entry<String, Double> entry :
                grades.get(studentId).entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " : "
                            + entry.getValue());

            total += entry.getValue();
        }

        double average =
                total / grades.get(studentId).size();

        System.out.println("Average = "
                + average);
    }


}

