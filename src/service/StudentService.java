package service;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import model.Student;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.txt";

    public StudentService() {
        loadFromFile();
    }

    // Add student
    public String addStudent(Student student) {
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                return "Student with this ID already exists!";
            }
        }
        students.add(student);
        saveToFile();
        return "Student added successfully!";
    }

    // Get all students
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // Update marks
    public String updateMarks(int id, int newMarks) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setMarks(newMarks);
                saveToFile();
                return "Marks updated successfully!";
            }
        }
        return "Student not found!";
    }

    // Delete student
    public String deleteStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                saveToFile();
                return "Student deleted successfully!";
            }
        }
        return "Student not found!";
    }

    // Search by ID
    public Student searchById(int id) {
        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }
        return null;
    }

    // Search by Name
    public ArrayList<Student> searchByName(String name) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }
        return result;
    }

    // Sort by Marks
    public void sortByMarks() {
        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = i + 1; j < students.size(); j++) {
                if (students.get(i).getMarks() > students.get(j).getMarks()) {
                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }
    }

    // Sort by Name
    public void sortByName() {
        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = i + 1; j < students.size(); j++) {
                if (students.get(i).getName()
                        .compareToIgnoreCase(students.get(j).getName()) > 0) {

                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }
    }

    // Save to file
    private void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                bw.write(s.getId() + "," + s.getName() + "," + s.getMarks());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    // Load from file
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String[] data = sc.nextLine().split(",");
                students.add(new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2])
                ));
            }
        } catch (Exception e) {
            System.out.println("Error loading file");
        }
    }
}
