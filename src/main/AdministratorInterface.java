package main;

import java.util.Scanner;

/**
 * Provides a command-line interface for an administrator to manage the system.
 */
public class AdministratorInterface {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Pre-populate with some data for easier testing
        CourseManagement.addCourse("CS101", "Intro to Java", 2);
        CourseManagement.addCourse("MA203", "Calculus I", 30);
        CourseManagement.addStudent("Alice Smith", "S001");
        CourseManagement.addStudent("Bob Johnson", "S002");
        System.out.println("\nWelcome to the Course Enrollment and Grade Management System!");

        while (true) {
            System.out.println("\n--- Administrator Menu ---");
            System.out.println("1. Add a new course");
            System.out.println("2. Enroll a student in a course");
            System.out.println("3. Assign a grade");
            System.out.println("4. View a student's overall grades");
            System.out.println("5. View total number of enrollments across all courses");
            System.out.println("6. Exit");
            System.out.print("Please select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter course code (e.g., CS102): ");
                    String code = scanner.nextLine();
                    System.out.print("Enter course name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter maximum capacity: ");
                    int capacity = Integer.parseInt(scanner.nextLine());
                    CourseManagement.addCourse(code, name, capacity);
                    break;
                case "2":
                    System.out.print("Enter student ID to enroll: ");
                    String studentId = scanner.nextLine();
                    Student studentToEnroll = CourseManagement.findStudentById(studentId);

                    if (studentToEnroll == null) {
                        System.out.println("Error: Student not found.");
                        continue;
                    }

                    System.out.print("Enter course code to enroll in: ");
                    String courseCode = scanner.nextLine();
                    Course courseToEnroll = CourseManagement.findCourseByCode(courseCode);

                    if (courseToEnroll == null) {
                        System.out.println("Error: Course not found.");
                        continue;
                    }
                    CourseManagement.enrollStudent(studentToEnroll, courseToEnroll);
                    break;
                case "3":
                    System.out.print("Enter student ID to assign grade: ");
                    String studentIdForGrade = scanner.nextLine();
                    Student studentForGrade = CourseManagement.findStudentById(studentIdForGrade);

                    if (studentForGrade == null) {
                        System.out.println("Error: Student not found.");
                        continue;
                    }

                    System.out.print("Enter course code: ");
                    String courseCodeForGrade = scanner.nextLine();
                    Course courseForGrade = CourseManagement.findCourseByCode(courseCodeForGrade);

                    if (courseForGrade == null) {
                        System.out.println("Error: Course not found.");
                        continue;
                    }

                    System.out.print("Enter grade: ");
                    String grade = scanner.nextLine();
                    CourseManagement.assignGrade(studentForGrade, courseForGrade, grade);
                    break;
                case "4":
                    System.out.print("Enter student ID to view grades: ");
                    String studentIdForCalc = scanner.nextLine();
                    Student studentToCalc = CourseManagement.findStudentById(studentIdForCalc);
                    if (studentToCalc != null) {
                        CourseManagement.calculateOverallGrade(studentToCalc);
                    } else {
                        System.out.println("Error: Student not found.");
                    }
                    break;
                case "5":
                    System.out.println("\nTotal enrollments across all courses: " + Course.getTotalEnrolledStudents());
                    break;
                case "6":
                    System.out.println("Exiting system. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}