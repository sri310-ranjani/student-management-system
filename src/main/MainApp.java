package main;

import java.util.Scanner;
import model.Student;
import service.StudentService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Marks by ID");
            System.out.println("4. Delete Student by ID");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("ID must be a number!");
                        sc.next();
                        break;
                    }
                    int id = sc.nextInt();
                    sc.nextLine(); // clear buffer

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Marks must be a number!");
                        sc.next();
                        break;
                    }
                    int marks = sc.nextInt();

                    System.out.println(
                        service.addStudent(new Student(id, name, marks))
                    );
                    break;

                case 2:
                    if (service.getAllStudents().isEmpty()) {
                        System.out.println("No students found!");
                    } else {
                        service.getAllStudents()
                               .forEach(s -> System.out.println(s));
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("ID must be a number!");
                        sc.next();
                        break;
                    }
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Marks must be a number!");
                        sc.next();
                        break;
                    }
                    int newMarks = sc.nextInt();

                    System.out.println(
                        service.updateMarks(updateId, newMarks)
                    );
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("ID must be a number!");
                        sc.next();
                        break;
                    }
                    int deleteId = sc.nextInt();

                    System.out.println(
                        service.deleteStudent(deleteId)
                    );
                    break;

                case 5:
                    System.out.println("Thank you! Program ended.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
