package ui;

import javax.swing.*;
import service.StudentService;
import model.Student;

public class StudentAppGUI {

    private StudentService service = new StudentService();

    public StudentAppGUI() {

        JFrame frame = new JFrame("Student Management System");
        frame.setSize(520, 560);
        frame.setLayout(null);

        JLabel l1 = new JLabel("ID:");
        JLabel l2 = new JLabel("Name:");
        JLabel l3 = new JLabel("Marks:");

        JTextField t1 = new JTextField();
        JTextField t2 = new JTextField();
        JTextField t3 = new JTextField();

        JTextArea output = new JTextArea();
        output.setEditable(false);
        JScrollPane sp = new JScrollPane(output);

        JButton add = new JButton("Add");
        JButton view = new JButton("View All");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");
        JButton searchId = new JButton("Search by ID");
        JButton searchName = new JButton("Search by Name");
        JButton sortMarks = new JButton("Sort by Marks");
        JButton sortName = new JButton("Sort by Name");

        l1.setBounds(30, 20, 100, 25);
        t1.setBounds(150, 20, 300, 25);

        l2.setBounds(30, 55, 100, 25);
        t2.setBounds(150, 55, 300, 25);

        l3.setBounds(30, 90, 100, 25);
        t3.setBounds(150, 90, 300, 25);

        add.setBounds(30, 130, 140, 30);
        view.setBounds(190, 130, 140, 30);
        update.setBounds(350, 130, 140, 30);

        delete.setBounds(30, 170, 140, 30);
        searchId.setBounds(190, 170, 140, 30);
        searchName.setBounds(350, 170, 140, 30);

        sortMarks.setBounds(120, 210, 140, 30);
        sortName.setBounds(280, 210, 140, 30);

        sp.setBounds(30, 260, 460, 240);

        frame.add(l1); frame.add(t1);
        frame.add(l2); frame.add(t2);
        frame.add(l3); frame.add(t3);
        frame.add(add); frame.add(view); frame.add(update);
        frame.add(delete); frame.add(searchId); frame.add(searchName);
        frame.add(sortMarks); frame.add(sortName);
        frame.add(sp);

        Runnable clear = () -> { t1.setText(""); t2.setText(""); t3.setText(""); };

        add.addActionListener(e -> {
            try {
                output.setText(service.addStudent(
                        new Student(
                                Integer.parseInt(t1.getText()),
                                t2.getText(),
                                Integer.parseInt(t3.getText())
                        )
                ));
                clear.run();
            } catch (Exception ex) {
                output.setText("Invalid input!");
            }
        });

        view.addActionListener(e -> {
            output.setText("ID | Name | Marks | Grade\n--------------------------\n");
            for (Student s : service.getAllStudents()) {
                output.append(
                        s.getId() + " | " +
                        s.getName() + " | " +
                        s.getMarks() + " | " +
                        s.getGrade() + "\n"
                );
            }
        });

        update.addActionListener(e -> {
            try {
                output.setText(service.updateMarks(
                        Integer.parseInt(t1.getText()),
                        Integer.parseInt(t3.getText())
                ));
                clear.run();
            } catch (Exception ex) {
                output.setText("Invalid input!");
            }
        });

        delete.addActionListener(e -> {
            try {
                output.setText(service.deleteStudent(
                        Integer.parseInt(t1.getText())
                ));
                clear.run();
            } catch (Exception ex) {
                output.setText("Invalid ID!");
            }
        });

        searchId.addActionListener(e -> {
            try {
                Student s = service.searchById(Integer.parseInt(t1.getText()));
                if (s == null) output.setText("Student not found!");
                else output.setText(
                        s.getId() + " | " +
                        s.getName() + " | " +
                        s.getMarks() + " | " +
                        s.getGrade()
                );
            } catch (Exception ex) {
                output.setText("Enter valid ID!");
            }
        });

        searchName.addActionListener(e -> {
            output.setText("");
            for (Student s : service.searchByName(t2.getText())) {
                output.append(
                        s.getId() + " | " +
                        s.getName() + " | " +
                        s.getMarks() + " | " +
                        s.getGrade() + "\n"
                );
            }
        });

        sortMarks.addActionListener(e -> {
            service.sortByMarks();
            output.setText("Sorted by Marks. Click View All.");
        });

        sortName.addActionListener(e -> {
            service.sortByName();
            output.setText("Sorted by Name. Click View All.");
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new StudentAppGUI();
    }
}
