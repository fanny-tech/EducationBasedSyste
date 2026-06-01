package EducationBasedSystem;

import java.util.Scanner;

public class Main {
    static int mark;
    static boolean running;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EducationBasedSystem educationBasedSystem = new EducationBasedSystem();

        int choice = 0;

        while (choice != 6) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Register Student");
            System.out.println("2. Register Course");
            System.out.println("3. Enroll Student");
            System.out.println("4. Assign Grade");
            System.out.println("5. View Performance");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Student Name: ");
                    String sname = sc.nextLine();

                    Student student = new Student(sid, sname);


                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Course Code: ");
                    String code = sc.nextLine();

                    System.out.print("Course Title: ");
                    String title = sc.nextLine();

                    educationBasedSystem.registerCourse(new Course(code, title));

                    break;

                case 3:

                    System.out.print("Student ID: ");
                    sid = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Course Code: ");
                    code = sc.nextLine();

                    educationBasedSystem.enrollStudent(sid, code);

                    break;

                case 4:

                    System.out.print("Student ID: ");
                    sid = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Course Code: ");
                    code = sc.nextLine();

                    System.out.print("Grade: ");
                    double grade = sc.nextDouble();

                    educationBasedSystem.assignGrade(sid, code, grade);

                    break;

                case 5:

                    System.out.print("Student ID: ");
                    sid = sc.nextInt();

                    educationBasedSystem.showPerformance(sid);

                    break;

                case 6:

                    System.out.println("Program Closed.");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }
}


