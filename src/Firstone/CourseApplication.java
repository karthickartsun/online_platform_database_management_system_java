package Firstone;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CourseApplication {

    JFrame frame;
    JLabel appLabel, nameLabel, dobLabel, bloodLabel,
    genderLabel, emailLabel, fatherLabel, motherLabel, qualificationLabel, phoneLabel, addressLabel, courseLabel, statusLabel;
    JTextField application_numberField, nameField, dobField, bloodField, emailField, fatherField, motherField, qualificationField, phoneField;
    JTextArea addressArea;
    JComboBox<String> genderBox, courseBox;
    JButton submitButton;

    int appNumber;

    public CourseApplication(String name, String dob, String blood, String gender, String email, String father, String mother, String qualification, String phone) {
        frame = new JFrame("Course Application Form");
        frame.setSize(1200, 900);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        
        JLabel heading1= new JLabel(" KSM Computer Coaching Center  ");
        heading1.setBounds(450, 0, 1500, 40);
        frame.add(heading1);
        heading1.setFont(new Font("Garamond",Font.BOLD,30));
       
        JLabel heading= new JLabel("  Application Form   ");
        heading.setBounds(100, 40, 1500, 40);
        frame.add(heading);
        heading.setFont(new Font("Garamond",Font.BOLD,30));
       

        // Auto-generate application number
        appNumber = generateApplicationNumber();

        // Labels and Fields (Left Side)
        appLabel = new JLabel("Application No:");
        appLabel.setBounds(30, 90, 150, 25);
        appLabel.setFont(new Font("Garamond",Font.BOLD,18));

        frame.add(appLabel);

        application_numberField = new JTextField(String.valueOf(appNumber));
        application_numberField.setBounds(160, 90, 200, 25);
        application_numberField.setEditable(false);
        frame.add(application_numberField);

        nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Garamond",Font.BOLD,18));
        nameLabel.setBounds(30, 130, 150, 25);
        frame.add(nameLabel);

        nameField = new JTextField(name);
        nameField.setBounds(160, 130, 200, 25);
        frame.add(nameField);

        dobLabel = new JLabel("DOB:");
        dobLabel.setBounds(30, 170, 150, 25);
        frame.add(dobLabel);
        dobLabel.setFont(new Font("Garamond",Font.BOLD,18));


        dobField = new JTextField(dob);
        dobField.setBounds(160, 170, 200, 25);
        frame.add(dobField);

        bloodLabel = new JLabel("Blood Group:");
        bloodLabel.setBounds(30, 210, 150, 25);
        frame.add(bloodLabel);
        bloodLabel.setFont(new Font("Garamond",Font.BOLD,18));


        bloodField = new JTextField(blood);
        bloodField.setBounds(160, 210, 200, 25);
        frame.add(bloodField);

        genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(30, 250, 150, 25);
        frame.add(genderLabel);
        genderLabel.setFont(new Font("Garamond",Font.BOLD,18));


        genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        genderBox.setSelectedItem(gender);
        genderBox.setBounds(160, 250, 200, 25);
        frame.add(genderBox);

        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(30, 290, 150, 25);
        frame.add(emailLabel);
        emailLabel.setFont(new Font("Garamond",Font.BOLD,18));


        emailField = new JTextField(email);
        emailField.setBounds(160, 290, 200, 25);
        frame.add(emailField);

        fatherLabel = new JLabel("Father's Name:");
        fatherLabel.setBounds(30, 330, 150, 25);
        frame.add(fatherLabel);
        fatherLabel.setFont(new Font("Garamond",Font.BOLD,18));

        fatherField = new JTextField(father);
        fatherField.setBounds(160, 330, 200, 25);
        frame.add(fatherField);

        motherLabel = new JLabel("Mother's Name:");
        motherLabel.setBounds(30, 370, 150, 25);
        frame.add(motherLabel);
        motherLabel.setFont(new Font("Garamond",Font.BOLD,18));

        motherField = new JTextField(mother);
        motherField.setBounds(160, 370, 200, 25);
        frame.add(motherField);

        qualificationLabel = new JLabel("Qualification:");
        qualificationLabel.setBounds(30, 410, 150, 25);
        frame.add(qualificationLabel);
        qualificationLabel.setFont(new Font("Garamond",Font.BOLD,18));


        qualificationField = new JTextField(qualification);
        qualificationField.setBounds(160, 410, 200, 25);
        frame.add(qualificationField);

        phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(30, 450, 150, 25);
        frame.add(phoneLabel);
        phoneLabel.setFont(new Font("Garamond",Font.BOLD,18));


        phoneField = new JTextField(phone);
        phoneField.setBounds(160, 450, 200, 25);
        frame.add(phoneField);

        addressLabel = new JLabel("Address:");
        addressLabel.setBounds(30, 490, 150, 25);
        frame.add(addressLabel);
        addressLabel.setFont(new Font("Garamond",Font.BOLD,18));

        addressArea = new JTextArea();
        addressArea.setBounds(160, 490, 200, 60);
        frame.add(addressArea);

        courseLabel = new JLabel("Course:");
        courseLabel.setBounds(30, 550, 150, 25);
        frame.add(courseLabel);
        courseLabel.setFont(new Font("Garamond",Font.BOLD,18));

        courseBox = new JComboBox<>(new String[]{    " ",
                "C Programming",
                "C++ Programming",
                "Java Programming",
                "Python Programming",
                "Web Designing",
                "Data Analysis",
                "Full Stack",
                "Data Science",
                "Advance Full Stack ",
                "Power BI Programming"
            });
        courseBox.setBounds(160, 550, 200, 25);
        frame.add(courseBox);

        // Submit Button
        submitButton = new JButton("Submit");
        submitButton.setBounds(160, 580, 100, 30);
        submitButton.setBackground(Color.GREEN);
        frame.add(submitButton);
        submitButton.setFont(new Font("Garamond",Font.BOLD,18));

        
        

        JLabel head= new JLabel("  Application Status   ");
        head.setBounds(600, 200, 1500, 40);
        frame.add(head);
        head.setFont(new Font("Garamond",Font.BOLD,30));
        // Status Label
        statusLabel = new JLabel();
        statusLabel.setBounds(600, 280, 350, 300);
        frame.add(statusLabel);
        statusLabel.setFont(new Font("Garamond",Font.BOLD,20));


        // Submit Action
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                submitApplication();
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private int generateApplicationNumber() {
        int appNo = 1000;
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/online_course", "root", "1234");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT MAX(application_number) FROM applications");
            if (rs.next()) {
                appNo = rs.getInt(1) + 1;
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return appNo;
    }

    private void submitApplication() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/online_course", "root", "1234");
            String query = "INSERT INTO applications (application_number, name, dob, blood_group, gender, email, father_name, mother_name, qualification, phone, address, course) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, appNumber);
            stmt.setString(2, nameField.getText());
            stmt.setString(3, dobField.getText());
            stmt.setString(4, bloodField.getText());
            stmt.setString(5, (String) genderBox.getSelectedItem());
            stmt.setString(6, emailField.getText());
            stmt.setString(7, fatherField.getText());
            stmt.setString(8, motherField.getText());
            stmt.setString(9, qualificationField.getText());
            stmt.setString(10, phoneField.getText());
            stmt.setString(11, addressArea.getText());
            stmt.setString(12, (String) courseBox.getSelectedItem());

            int i = stmt.executeUpdate();
            if (i > 0) {
                statusLabel.setText("<html>Application Done Successfully!<br><br>" +
                        "App No: " + appNumber + "<br>" +
                        "Name: " + nameField.getText() + "<br>" +
                        "DOB: " + dobField.getText() + "<br>" +
                        "Course: " + courseBox.getSelectedItem() + "<br>" +
                        "Phone: " + phoneField.getText() + "</html>");
            } else {
                JOptionPane.showMessageDialog(frame, "Submission failed!");
            }

            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}