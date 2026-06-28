package course.management;

import java.util.ArrayList;
import java.util.HashMap;

public class Student {
    private String name;
    private String id;
    private ArrayList<Course> enrolledCourses;
    private HashMap<String, Double> grades; // Maps Course Code to Grade

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public ArrayList<Course> getEnrolledCourses() { return enrolledCourses; }

    public void enrollInCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    public void assignGrade(Course course, double grade) {
        if (enrolledCourses.contains(course)) {
            grades.put(course.getCourseCode(), grade);
        }
    }

    public HashMap<String, Double> getGrades() {
        return grades;
    }
}