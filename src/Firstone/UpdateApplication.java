package Firstone;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateApplication {

    JFrame frame;
    JLabel appLabel, phoneLabel, courseLabel;
    JTextField application_numberField, phoneField;
    JComboBox<String> courseBox;
    JButton fetchButton, updateButton;

    public UpdateApplication() {
        frame = new JFrame("Update Application");
        frame.setSize(600, 500);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        
        JLabel heading1= new JLabel(" KSM Computer Coaching Center  ");
        heading1.setBounds(70, 0, 1500, 40);
        frame.add(heading1);
        heading1.setFont(new Font("Garamond",Font.BOLD,30));
        
        JLabel heading= new JLabel(" To Update the Application  ");
        heading.setBounds(130,40, 1500, 40);
        frame.add(heading);
        heading.setFont(new Font("Garamond",Font.BOLD,25));
       
       

        appLabel = new JLabel("Enter Application No:");
        appLabel.setBounds(130, 290, 150, 25);
        appLabel.setFont(new Font("Garamond",Font.BOLD,15));
        frame.add(appLabel);

        application_numberField = new JTextField();
        application_numberField.setBounds(290, 290, 150, 25);
        frame.add(application_numberField);

        fetchButton = new JButton("Get");
        fetchButton.setBounds(250, 350, 100, 30);
        frame.add(fetchButton);
        fetchButton.setFont(new Font("Garamond",Font.BOLD,15));


        courseLabel = new JLabel("Course:");
        courseLabel.setBounds(30, 120, 100, 25);
        courseLabel.setVisible(false);
        courseLabel.setFont(new Font("Garamond",Font.BOLD,15));

        frame.add(courseLabel);

        courseBox = new JComboBox<>(new String[]{
        		"C Programming",
                "C++ Programming",
                "Java Programming",
                "Python Programming",
                "Web Designing",
                "Data Analysis",
                "Full Stack",
                "Data Science",
                "Advance Full Stack ",
                "Power BI Programming"});
        courseBox.setBounds(150, 120, 150, 25);
        courseBox.setVisible(false);
        frame.add(courseBox);

        phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(30, 160, 100, 25);
        phoneLabel.setFont(new Font("Garamond",Font.BOLD,15));

        phoneLabel.setVisible(false);
        frame.add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(150, 160, 150, 25);
        phoneField.setVisible(false);
        frame.add(phoneField);

        updateButton = new JButton("Update");
        updateButton.setBounds(150, 200, 100, 30);
        updateButton.setVisible(false);
        updateButton.setFont(new Font("Garamond",Font.BOLD,15));

        frame.add(updateButton);

        fetchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fetchDetails();
            }
        });

        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateDetails();
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private void fetchDetails() {
        try {
            int appNo = Integer.parseInt(application_numberField.getText());
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/online_course", "root", "1234");
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM applications WHERE application_number = ?");
            stmt.setInt(1, appNo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                courseBox.setSelectedItem(rs.getString("course"));
                phoneField.setText(rs.getString("phone"));

                courseLabel.setVisible(true);
                courseBox.setVisible(true);
                phoneLabel.setVisible(true);
                phoneField.setVisible(true);
                updateButton.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(frame, "Application not found.");
            }

            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error fetching details: " + e.getMessage());
        }
    }

    private void updateDetails() {
        try {
            int appNo = Integer.parseInt(application_numberField.getText());
            String newCourse = (String) courseBox.getSelectedItem();
            String newPhone = phoneField.getText();

            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/online_course", "root", "1234");
            PreparedStatement stmt = conn.prepareStatement("UPDATE applications SET course = ?, phone = ? WHERE application_number = ?");
            stmt.setString(1, newCourse);
            stmt.setString(2, newPhone);
            stmt.setInt(3, appNo);

            int i = stmt.executeUpdate();
            if (i > 0) {
                JOptionPane.showMessageDialog(frame, "Application updated successfully.");
            } else {
                JOptionPane.showMessageDialog(frame, "Update failed.");
            }

            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error updating details: " + e.getMessage());
        }
    }
}