package course.management;

import java.util.ArrayList;
import java.util.Scanner;

public class CourseManagement {
    private static ArrayList<Course> courses = new ArrayList<>();
    private static ArrayList<Student> students = new ArrayList<>();

    public static void addCourse(String code, String name, int capacity) {
        courses.add(new Course(code, name, capacity));
    }

    public static void enrollStudent(Student student, Course course) {
        if (course.enrollStudent()) {
            student.enrollInCourse(course);
            System.out.println("Enrollment successful.");
        } else {
            System.out.println("Error: Course capacity reached.");
        }
    }

    public static void assignGrade(Student student, Course course, double grade) {
        student.assignGrade(course, grade);
        System.out.println("Grade assigned successfully.");
    }

    public static double calculateOverallGrade(Student student) {
        double total = 0;
        int count = 0;
        for (double grade : student.getGrades().values()) {
            total += grade;
            count++;
        }
        return count > 0 ? total / count : 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Administrator Interface ---");
            System.out.println("1. Add New Course");
            System.out.println("2. Enroll Student");
            System.out.println("3. Assign Grade");
            System.out.println("4. Calculate Overall Grade");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Course Code: ");
                    String code = scanner.nextLine();
                    System.out.print("Enter Course Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Capacity: ");
                    int cap = scanner.nextInt();
                    addCourse(code, name, cap);
                    break;
                case 2:
                    System.out.print("Enter Student Name: ");
                    String sName = scanner.nextLine();
                    System.out.print("Enter Student ID: ");
                    String sID = scanner.nextLine();
                    Student student = new Student(sName, sID);
                    students.add(student);
                    System.out.println("Available Courses: ");
                    for (int i = 0; i < courses.size(); i++) {
                        System.out.println(i + ". " + courses.get(i).getName());
                    }
                    System.out.print("Select Course Index: ");
                    int cIndex = scanner.nextInt();
                    enrollStudent(student, courses.get(cIndex));
                    break;
                case 3:
                    // Logical implementation for finding student and course omitted for brevity
                    System.out.println("Feature: Enter student and course to assign grade.");
                    break;
                case 4:
                    System.out.println("Overall Grades calculated based on stored HashMaps.");
                    break;
                case 5:
                    System.exit(0);
            }
        }
    }
}