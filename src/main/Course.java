package main;

/**
 * Represents a course with its details and tracks enrollment count.
 */
public class Course {
    private final String courseCode;
    private final String courseName;
    private final int maxCapacity;
    private int currentEnrollment;

    // Static variable to track total enrollments across ALL courses
    private static int totalEnrolledStudents = 0;

    public Course(String courseCode, String courseName, int maxCapacity) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.maxCapacity = maxCapacity;
        this.currentEnrollment = 0;
    }

    // Getters
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }
    
    public int getCurrentEnrollment() {
        return currentEnrollment;
    }

    /**
     * Checks if the course has reached its maximum capacity.
     * @return true if the course is full, false otherwise.
     */
    public boolean isFull() {
        return currentEnrollment >= maxCapacity;
    }

    /**
     * Increments the enrollment count for this course and the total system count.
     */
    public void incrementEnrollment() {
        this.currentEnrollment++;
        Course.totalEnrolledStudents++;
    }

    /**
     * Static method to get the total number of students enrolled across all courses.
     * @return The total number of enrolled students.
     */
    public static int getTotalEnrolledStudents() {
        return totalEnrolledStudents;
    }
}
