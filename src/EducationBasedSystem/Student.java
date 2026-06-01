package EducationBasedSystem;

import java.util.ArrayList;

public class Student  extends Person {
    private String course;
    private String Grade;
    private ArrayList<Course> courses;

    public Student(int id, String name, String email, String course, String grade) {
        super(id, name);
        this.course = course;
        this.Grade = grade;
        this.courses = new ArrayList<>();
    }

    public Student(int id, String name ) {
        super(id, name);
    }

    public void Enrollecourse(String Couser) {

    }

    public void viewGrades() {

    }

    public void viewperformance() {

    }

    public void addCourse(Course course) {
        courses.add(course);


        }

    @Override
    public String toString() {
        return "Student{" +
                "course='" + course + '\'' +
                ", Grade='" + Grade + '\'' +
                ", courses=" + courses +
                '}';
    }
}



