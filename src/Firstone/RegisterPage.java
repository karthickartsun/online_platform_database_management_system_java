package Firstone;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RegisterPage implements ActionListener {

    JFrame frame;
    JTextField nameField, dobField, bloodField, emailField, fatherField, motherField,
               phoneField, qualificationField, nativeField, usernameField;
    JPasswordField passwordField;
    JComboBox<String> genderBox, communityBox;
    JButton submitButton;

    public RegisterPage() {
        registerForm();
    }

    public void registerForm() {
        frame = new JFrame("Student Registration");
        frame.setSize(900, 600);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JLabel heading1= new JLabel(" KSM Computer Coaching Center  ");
        heading1.setBounds(250, 0, 1500, 40);
        frame.add(heading1);
        heading1.setFont(new Font("Garamond",Font.BOLD,30));
       

        JLabel heading = new JLabel("Register New Student");
        heading.setBounds(330, 50, 250, 30);
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(heading);
        heading.setFont(new Font("Garamond",Font.BOLD,25));


        // Username & Password
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 100, 120, 25);
        
        userLabel.setFont(new Font("Garamond",Font.BOLD,22));

        frame.add(userLabel);
        usernameField = new JTextField();
        usernameField.setBounds(180, 100, 200, 25);
        frame.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(500, 100, 120, 25);
        frame.add(passLabel);
        passLabel.setFont(new Font("Garamond",Font.BOLD,20));

        passwordField = new JPasswordField();
        passwordField.setBounds(630, 100, 200, 25);
        frame.add(passwordField);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 150, 120, 25);
        frame.add(nameLabel);
        nameLabel.setFont(new Font("Garamond",Font.BOLD,20));

        nameField = new JTextField();
        nameField.setBounds(180, 150, 200, 25);
        frame.add(nameField);

        JLabel dobLabel = new JLabel("Date of Birth:");
        dobLabel.setBounds(500, 150, 120, 25);
        dobLabel.setFont(new Font("Garamond",Font.BOLD,20));

        frame.add(dobLabel);
        dobField = new JTextField();
        dobField.setBounds(630, 150, 200, 25);
        frame.add(dobField);

        JLabel bloodLabel = new JLabel("Blood Group:");
        bloodLabel.setBounds(50, 200, 120, 25);
        frame.add(bloodLabel);
        bloodLabel.setFont(new Font("Garamond",Font.BOLD,20));

        bloodField = new JTextField();
        bloodField.setBounds(180, 200, 200, 25);
        frame.add(bloodField);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(500, 200, 120, 25);
        frame.add(genderLabel);
        genderLabel.setFont(new Font("Garamond",Font.BOLD,20));

        genderBox = new JComboBox<>(new String[] { "Male", "Female", "Other" });
        genderBox.setBounds(630, 200, 200, 25);
        frame.add(genderBox);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 250, 120, 25);
        frame.add(emailLabel);
        emailLabel.setFont(new Font("Garamond",Font.BOLD,20));

        emailField = new JTextField();
        emailField.setBounds(180, 250, 200, 25);
        frame.add(emailField);

        JLabel fatherLabel = new JLabel("Father's Name:");
        fatherLabel.setBounds(50, 300, 120, 25);
        frame.add(fatherLabel);
        fatherLabel.setFont(new Font("Garamond",Font.BOLD,15));

        fatherField = new JTextField();
        fatherField.setBounds(180, 300, 200, 25);
        frame.add(fatherField);

        JLabel motherLabel = new JLabel("Mother's Name:");
        motherLabel.setBounds(500, 300, 120, 25);
        frame.add(motherLabel);
        motherLabel.setFont(new Font("Garamond",Font.BOLD,15));

        motherField = new JTextField();
        motherField.setBounds(630, 300, 200, 25);
        frame.add(motherField);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(500, 250, 200, 25);
        frame.add(phoneLabel);
        phoneLabel.setFont(new Font("Garamond",Font.BOLD,20));

        phoneField = new JTextField();
        phoneField.setBounds(630, 250, 200,25);
        frame.add(phoneField);

        JLabel qualificationLabel = new JLabel("Qualification:");
        qualificationLabel.setBounds(50, 350, 120, 25);
        frame.add(qualificationLabel);
        qualificationLabel.setFont(new Font("Garamond",Font.BOLD,20));

        qualificationField = new JTextField();
        qualificationField.setBounds(180, 350, 200, 25);
        frame.add(qualificationField);

        JLabel communityLabel = new JLabel("Community:");
        communityLabel.setBounds(500, 350, 120, 25);
        frame.add(communityLabel);
        communityLabel.setFont(new Font("Garamond",Font.BOLD,20));

        communityBox = new JComboBox<>(new String[] { "OC", "BC", "MBC", "SC", "ST" });
        communityBox.setBounds(630, 350, 200, 20);
        frame.add(communityBox);

        JLabel nativeLabel = new JLabel("Native Place:");
        nativeLabel.setBounds(280, 420, 120, 25);
        frame.add(nativeLabel);
        nativeLabel.setFont(new Font("Garamond",Font.BOLD,20));

        nativeField = new JTextField();
        nativeField.setBounds(400, 420, 200, 25);
        frame.add(nativeField);

        submitButton = new JButton("Submit");
        submitButton.setBounds(400, 490, 100, 30);
        submitButton.setBackground(Color.BLUE);
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("Garamond",Font.BOLD,20));

        submitButton.addActionListener(this);
        frame.add(submitButton);

        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String name = nameField.getText().trim();
        String dob = dobField.getText().trim();
        String blood = bloodField.getText().trim();
        String gender = (String) genderBox.getSelectedItem();
        String email = emailField.getText().trim();
        String father = fatherField.getText().trim();
        String mother = motherField.getText().trim();
        String phone = phoneField.getText().trim();
        String qualification = qualificationField.getText().trim();
        String community = (String) communityBox.getSelectedItem();
        String nativePlace = nativeField.getText().trim();

        if (username.isEmpty() || password.isEmpty() || name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill all required fields.");
            return;
        }

        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/online_course", "root", "1234");

            // Insert into users table
            String insertUser = "INSERT INTO users (username, password) VALUES (?, ?)";
            PreparedStatement userStmt = conn.prepareStatement(insertUser);
            userStmt.setString(1, username);
            userStmt.setString(2, password);
            userStmt.executeUpdate();

            // Insert into students table
            String insertStudent = "INSERT INTO students (name, dob, blood, gender, email, father_name, mother_name, phone, qualification, community, native_place, username, password ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(insertStudent);
            stmt.setString(1, name);
            stmt.setString(2, dob);
            stmt.setString(3, blood);
            stmt.setString(4, gender);
            stmt.setString(5, email);
            stmt.setString(6, father);
            stmt.setString(7, mother);
            stmt.setString(8, phone);
            stmt.setString(9, qualification);
            stmt.setString(10, community);
            stmt.setString(11, nativePlace);
            stmt.setString(12, username);
            stmt.setString(13, password);
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(frame, "Registration Successful!");
            conn.close();
            frame.dispose();
            new LoginPage(); // Go to login after register
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new RegisterPage();
    }
}