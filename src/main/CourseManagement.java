package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * A static utility class to manage courses, students, and enrollments.
 */
public class CourseManagement {
    private static final List<Course> courseList = new ArrayList<>();
    private static final List<Student> studentList = new ArrayList<>();

    // Static method to add a new course
    public static void addCourse(String code, String name, int capacity) {
        Course newCourse = new Course(code, name, capacity);
        courseList.add(newCourse);
        System.out.println("Course added: " + name + " (" + code + ")");
    }
    
    // Static method to add a new student (for simulation purposes)
    public static void addStudent(String name, String id) {
        Student newStudent = new Student(name, id);
        studentList.add(newStudent);
        System.out.println("Student added: " + name + " (" + id + ")");
    }

    // Static method to enroll a student in a course
    public static void enrollStudent(Student student, Course course) {
        if (course.isFull()) {
            System.out.println("Error: Course " + course.getCourseCode() + " is full. Cannot enroll " + student.getName() + ".");
            return;
        }
        student.enrollInCourse(course);
        course.incrementEnrollment();
        System.out.println("Student " + student.getName() + " successfully enrolled in " + course.getCourseCode());
    }

    // Static method to assign a grade
    public static void assignGrade(Student student, Course course, String grade) {
        student.assignGrade(course, grade);
    }

    // Static method to calculate and display a student's overall grade
    public static void calculateOverallGrade(Student student) {
        Map<Course, String> grades = student.getEnrolledCourses();
        if (grades.isEmpty()) {
            System.out.println(student.getName() + " is not enrolled in any courses.");
            return;
        }
        
        System.out.println("\n--- Grades for " + student.getName() + " (" + student.getStudentId() + ") ---");
        double totalPoints = 0;
        int gradedCourses = 0;

        for (Map.Entry<Course, String> entry : grades.entrySet()) {
            System.out.println("Course: " + entry.getKey().getCourseName() + " | Grade: " + entry.getValue());
            // This is a simplified grade calculation assuming grades are numerical strings
            try {
                double gradeValue = Double.parseDouble(entry.getValue());
                totalPoints += gradeValue;
                gradedCourses++;
            } catch (NumberFormatException e) {
                // Ignore non-numerical grades like "Not Assigned"
            }
        }

        if (gradedCourses > 0) {
            System.out.printf("Overall Average Grade: %.2f%n", (totalPoints / gradedCourses));
        } else {
            System.out.println("No numerical grades assigned yet.");
        }
         System.out.println("----------------------------------------");
    }

    // Helper methods to find objects
    public static Course findCourseByCode(String code) {
        for (Course course : courseList) {
            if (course.getCourseCode().equalsIgnoreCase(code)) {
                return course;
            }
        }
        return null;
    }

    public static Student findStudentById(String id) {
        for (Student student : studentList) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }
}