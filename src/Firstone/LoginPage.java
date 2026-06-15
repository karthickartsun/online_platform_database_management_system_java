package Firstone;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginPage implements ActionListener 
{

    JFrame frame;
    JLabel titleLabel, usernameLabel, passwordLabel;
    JTextField usernameField;
    JPasswordField passwordField;
    JButton submitButton, clearButton;

    public LoginPage()
    {
        loginPage();
    }

    public void loginPage() {
        frame = new JFrame("Login Page");
        frame.setSize(600, 500);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JLabel heading= new JLabel(" KSM Computer Coaching Center  ");
        heading.setBounds(70, 50, 1500, 40);
        frame.add(heading);
        heading.setFont(new Font("Garamond",Font.BOLD,30));
        

        titleLabel = new JLabel("Login to Continue");
        titleLabel.setBounds(216, 170, 200, 30);
        titleLabel.setFont(new Font("Garamond",Font.BOLD,22));

        usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(159, 270, 100, 25);
        usernameLabel.setFont(new Font("Garamond",Font.BOLD,19));

        usernameField = new JTextField();
        usernameField.setBounds(250, 270, 180, 25);
        

        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(160, 300, 100, 25);
        passwordLabel.setFont(new Font("Garamond",Font.BOLD,19));


        passwordField = new JPasswordField();
        passwordField.setBounds(250, 300, 180, 25);

        submitButton = new JButton("Submit");
        submitButton.setBounds(300, 400, 100, 30);
        submitButton.setBackground(Color.GREEN);
        submitButton.addActionListener(this);
        submitButton.setFont(new Font("Garamond",Font.BOLD,19));


        clearButton = new JButton("Clear");
        clearButton.setBounds(180, 400, 100, 30);
        clearButton.setBackground(Color.LIGHT_GRAY);
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.addActionListener(this);
        clearButton.setFont(new Font("Garamond",Font.BOLD,19));


        frame.add(titleLabel);
        frame.add(usernameLabel);
        frame.add(usernameField);
        frame.add(passwordLabel);
        frame.add(passwordField);
        frame.add(submitButton);
        frame.add(clearButton);

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clearButton) {
            usernameField.setText("");
            passwordField.setText("");
        }

        if (e.getSource() == submitButton) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all fields!");
                return;
            }

            try {
                Connection conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/online_course", "root", "1234");

                // Step 1: Check username and password in 'users' table
                String loginQuery = "SELECT * FROM users WHERE username = ? AND password = ?";
                PreparedStatement loginStmt = conn.prepareStatement(loginQuery);
                loginStmt.setString(1, username);
                loginStmt.setString(2, password);
                ResultSet loginRs = loginStmt.executeQuery();

                if (loginRs.next()) {
                    // Step 2: Fetch full user details from 'students' table
                    String studentQuery = "SELECT * FROM students WHERE username = ?";
                    PreparedStatement studentStmt = conn.prepareStatement(studentQuery);
                    studentStmt.setString(1, username);
                    ResultSet studentRs = studentStmt.executeQuery();

                    if (studentRs.next()) {
                        String name = studentRs.getString("name");
                        String dob = studentRs.getString("dob");
                        String blood = studentRs.getString("blood");
                        String gender = studentRs.getString("gender");
                        String email = studentRs.getString("email");
                        String father = studentRs.getString("father_name");
                        String mother = studentRs.getString("mother_name");
                        String qualification = studentRs.getString("qualification");
                        String phone = studentRs.getString("phone");

                        JOptionPane.showMessageDialog(frame, "Login Successful!");
                        frame.dispose();
                        new MainMenu(name, dob, blood, gender, email, father, mother, qualification, phone);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Student details not found! Please register first.");
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid username or password!");
                }

                conn.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}