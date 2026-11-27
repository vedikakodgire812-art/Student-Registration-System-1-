
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentRegistrationSystem extends JFrame implements ActionListener {

    JLabel title, nameLabel, rollLabel, branchLabel, yearLabel,
           genderLabel, emailLabel, phoneLabel;

    JTextField nameField, rollField, emailField, phoneField;

    JComboBox<String> branchBox, yearBox;

    JRadioButton male, female, other;
    ButtonGroup genderGroup;

    JButton registerButton, resetButton;

    JTextArea outputArea;

    StudentRegistrationSystem() {

        setTitle("vedika kodgire Roll No:- IT2372 Division:- C");
        setSize(550, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        title = new JLabel("STUDENT REGISTRATION");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(100, 20, 350, 30);
        add(title);

        nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(50, 80, 120, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(190, 80, 250, 25);
        add(nameField);

        rollLabel = new JLabel("Roll Number:");
        rollLabel.setBounds(50, 125, 120, 25);
        add(rollLabel);

        rollField = new JTextField();
        rollField.setBounds(190, 125, 250, 25);
        add(rollField);

        branchLabel = new JLabel("Branch:");
        branchLabel.setBounds(50, 170, 120, 25);
        add(branchLabel);

        String[] branches = {
            "Select Branch", "Computer Engineering",
            "Information Technology", "Mechanical",
            "Civil", "Electrical"
        };

        branchBox = new JComboBox<>(branches);
        branchBox.setBounds(190, 170, 250, 25);
        add(branchBox);

        yearLabel = new JLabel("Academic Year:");
        yearLabel.setBounds(50, 215, 120, 25);
        add(yearLabel);

        String[] years = {
            "Select Year", "First Year", "Second Year",
            "Third Year", "Final Year"
        };

        yearBox = new JComboBox<>(years);
        yearBox.setBounds(190, 215, 250, 25);
        add(yearBox);

        genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 260, 120, 25);
        add(genderLabel);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");

        male.setBounds(190, 260, 70, 25);
        female.setBounds(270, 260, 80, 25);
        other.setBounds(360, 260, 80, 25);

        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);

        add(male);
        add(female);
        add(other);

        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 305, 120, 25);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(190, 305, 250, 25);
        add(emailField);

        phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(50, 350, 120, 25);
        add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(190, 350, 250, 25);
        add(phoneField);

        registerButton = new JButton("Register");
        registerButton.setBounds(130, 400, 120, 35);
        add(registerButton);

        resetButton = new JButton("Reset");
        resetButton.setBounds(280, 400, 120, 35);
        add(resetButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBounds(50, 455, 440, 130);
        add(scrollPane);

        registerButton.addActionListener(this);
        resetButton.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == registerButton) {

            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();
            String branch = (String) branchBox.getSelectedItem();
            String year = (String) yearBox.getSelectedItem();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();

            String gender = "";

            if (male.isSelected())
                gender = "Male";
            else if (female.isSelected())
                gender = "Female";
            else if (other.isSelected())
                gender = "Other";

            if (name.isEmpty() || roll.isEmpty() ||
                email.isEmpty() || phone.isEmpty() ||
                gender.isEmpty() ||
                branchBox.getSelectedIndex() == 0 ||
                yearBox.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(
                    this, "Please fill all the fields!"
                );
                return;
            }

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                JOptionPane.showMessageDialog(this, "Enter a valid email!");
                return;
            }

            if (!phone.matches("[0-9]{10}")) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid 10-digit phone number!"
                );
                return;
            }

            outputArea.setText(
                "STUDENT REGISTRATION SUCCESSFUL\n\n" +
                "Name: " + name + "\n" +
                "Roll Number: " + roll + "\n" +
                "Branch: " + branch + "\n" +
                "Academic Year: " + year + "\n" +
                "Gender: " + gender + "\n" +
                "Email: " + email + "\n" +
                "Phone: " + phone
            );

            JOptionPane.showMessageDialog(
                this, "Student Registered Successfully!"
            );
        }

        if (e.getSource() == resetButton) {

            nameField.setText("");
            rollField.setText("");
            emailField.setText("");
            phoneField.setText("");

            branchBox.setSelectedIndex(0);
            yearBox.setSelectedIndex(0);

            genderGroup.clearSelection();
            outputArea.setText("");
        }
    }

    public static void main(String[] args) {
        new StudentRegistrationSystem();
    }
}
