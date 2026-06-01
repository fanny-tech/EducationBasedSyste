package EducationBasedSystem;

import java.util.ArrayList;

public class Course {
    private String coursecode;
    private String coursename;
    private int credit;
    private ArrayList<Student> students;

    //consrtuct

    public Course(String coursecode, String coursename) {
        this.coursecode = coursecode;
        this.coursename = coursename;
        this.credit = credit;
        this.students = new ArrayList<>();


    }

    public Course() {

    }

    public String getCoursecode() {
        return coursecode;
    }

    public void setCoursecode(String coursecode) {
        this.coursecode = coursecode;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }

    public int getCredit() {
        return credit;

    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public String getCourseName() {
        return coursename;
    }


    @Override
    public String toString() {
        return "Course{" +
                "coursecode='" + coursecode + '\'' +
                ", coursename='" + coursename + '\'' +
                ", credit=" + credit +
                '}';
    }

    public boolean isvalidcourse() {

        return !coursecode.isEmpty() || coursename.isEmpty();
    }

    public void addStudent(Student student) {
        students.add(student);

    }

}



