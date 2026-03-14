import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementSystem {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Management System");
        frame.setSize(500,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        DefaultListModel<String> studentModel = new DefaultListModel<>();
        JList<String> studentList = new JList<>(studentModel);

        JTextField idField = new JTextField(10);
        JTextField nameField = new JTextField(10);
        JTextField courseField = new JTextField(10);

        JButton addButton = new JButton("Add Student");
        JButton deleteButton = new JButton("Delete Student");

        JPanel inputPanel = new JPanel();

        inputPanel.add(new JLabel("ID"));
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Name"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Course"));
        inputPanel.add(courseField);

        inputPanel.add(addButton);
        inputPanel.add(deleteButton);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(studentList), BorderLayout.CENTER);

        // Add Student
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String id = idField.getText();
                String name = nameField.getText();
                String course = courseField.getText();

                if(!id.isEmpty() && !name.isEmpty() && !course.isEmpty()){

                    String student = "ID: " + id + " | Name: " + name + " | Course: " + course;
                    studentModel.addElement(student);

                    idField.setText("");
                    nameField.setText("");
                    courseField.setText("");

                } else {

                    JOptionPane.showMessageDialog(frame,"Please fill all fields");

                }
            }
        });

        // Delete Student
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int index = studentList.getSelectedIndex();

                if(index != -1){
                    studentModel.remove(index);
                } else {
                    JOptionPane.showMessageDialog(frame,"Select student to delete");
                }

            }
        });

        frame.setVisible(true);
    }
}