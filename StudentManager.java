package service;

import model.Student;
import java.util.*;

public class StudentManager implements RecordActions {
    private Map<Integer, Student> studentMap;

    public StudentManager() {
        studentMap = new HashMap<>();
    }

    @Override
    public void addStudent(Student student) {
        if (studentMap.containsKey(student.getRollNo())) {
            System.out.println("Error: Duplicate Roll Number!");
        } else {
            studentMap.put(student.getRollNo(), student);
            System.out.println("Student added successfully.\n");
        }
    }

    @Override
    public void deleteStudent(int rollNo) {
        if (studentMap.remove(rollNo) != null) {
            System.out.println("Student deleted successfully.\n");
        } else {
            System.out.println("Student not found!\n");
        }
    }

    @Override
    public void updateStudent(int rollNo, String course, double marks) {
        Student student = studentMap.get(rollNo);
        if (student != null) {
            student.setCourse(course);
            student.setMarks(marks);
            System.out.println("Student updated successfully.\n");
        } else {
            System.out.println("Student not found!\n");
        }
    }

    @Override
    public Student searchStudent(int rollNo) {
        return studentMap.get(rollNo);
    }

    @Override
    public void viewAllStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("No students found.\n");
            return;
        }
        for (Student s : studentMap.values()) {
            s.displayInfo();
        }
    }
}

