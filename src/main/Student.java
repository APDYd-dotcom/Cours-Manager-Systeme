package main;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a student with their information and enrolled courses.
 */
public class Student {
    private String name;
    private final String studentId;
    private final Map<Course, String> enrolledCourses;

    public Student(String name, String studentId) {
        this.name = name;
        this.studentId = studentId;
        this.enrolledCourses = new HashMap<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public Map<Course, String> getEnrolledCourses() {
        return enrolledCourses;
    }

    /**
     * Enrolls the student in a given course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        enrolledCourses.put(course, "Not Assigned");
    }

    /**
     * Assigns a grade to the student for a specific course.
     * @param course The course for which the grade is assigned.
     * @param grade The grade to be assigned.
     */
    public void assignGrade(Course course, String grade) {
        if (enrolledCourses.containsKey(course)) {
            enrolledCourses.put(course, grade);
            System.out.println("Grade '" + grade + "' assigned to " + this.name + " for course " + course.getCourseCode());
        } else {
            System.out.println("Error: Student " + this.name + " is not enrolled in course " + course.getCourseCode());
        }
    }
}