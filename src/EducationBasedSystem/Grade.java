package EducationBasedSystem;

public class Grade {
    private Student student;
    private Course course;
    private double mark;

    public Grade(Student student, Course course, double mark) {

        if (mark>0 || mark<100){
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
        this.student = student;
        this.course = course;
        this.mark = mark;

    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }


    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        if (mark > 0 || mark < 100) {
            throw new IllegalArgumentException("mark must be between 0 and 100");
        }
        this.mark = mark;
    }
        @Override
        public String toString () {
            return "Student: " + student.getName()
                    + ", Course: " + course.getCourseName()
                    + ", Mark: " + mark;
        }
    }


