package main;

import java.util.ArrayList;

public class StudentManagement {

    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(int id, String name, String branch) {
        Student s = new Student(id, name, branch);
        students.add(s);
        System.out.println("Student Added Successfully!");
    }

    // View Students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Search Student by ID
    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student Found: " + s);
                return;
            }
        }
        System.out.println("Student Not Found!");
    }

    // Delete Student by ID
    public void deleteStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println("Student Deleted Successfully!");
                return;
            }
        }
        System.out.println("Student Not Found!");
    }
}
