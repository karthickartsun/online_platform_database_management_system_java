package Firstone;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu {

    JFrame frame;
    JButton applyButton, updateButton, deleteButton, logoutButton;
    JLabel welcomeLabel;

    String name, dob, blood, gender, email, father, mother, qualification, phone;

    public MainMenu(String name, String dob, String blood, String gender, String email,
                    String father, String mother, String qualification, String phone) {
        this.name = name;
        this.dob = dob;
        this.blood = blood;
        this.gender = gender;
        this.email = email;
        this.father = father;
        this.mother = mother;
        this.qualification = qualification;
        this.phone = phone;

        frame = new JFrame("Main Menu");
        frame.setSize(600, 500);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        
        JLabel heading1= new JLabel(" KSM Computer Coaching Center  ");
        heading1.setBounds(80, 0, 1500, 40);
        frame.add(heading1);
        heading1.setFont(new Font("Garamond",Font.BOLD,30));
       

        welcomeLabel = new JLabel("Welcome, " + name);
        welcomeLabel.setBounds(170, 70, 250, 30);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(welcomeLabel);
        welcomeLabel.setFont(new Font("Garamond",Font.BOLD,25));

        

        applyButton = new JButton("Apply to Course");
        applyButton.setBounds(180, 150, 200, 30);
        applyButton.setBackground(Color.green);
        applyButton.setForeground(Color.BLACK);

        applyButton.setFont(new Font("Garamond",Font.BOLD,15));

        applyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new CourseApplication (name, dob, blood, gender, email, father, mother, qualification, phone);
            }
        });

        updateButton = new JButton("Update");
        updateButton.setBounds(180, 200, 200, 30);
        
        updateButton.setFont(new Font("Garamond",Font.BOLD,15));

        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new UpdateApplication(); // Call your update form class
            }
        });

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(180, 250, 200, 30);
        deleteButton.setBackground(Color.YELLOW);
        deleteButton.setForeground(Color.BLACK);


        deleteButton.setFont(new Font("Garamond",Font.BOLD,15));

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new DeleteApplication(); // Call your delete form class
            }
        });

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(180, 290, 200, 30);
        logoutButton.setBackground(Color.RED);
        logoutButton.setFont(new Font("Garamond",Font.BOLD,15));

        logoutButton.setForeground(Color.WHITE);
        logoutButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Logout Successful!");
                frame.dispose();
                new HomePage(); // Go back to home or login
            }
        });

        frame.add(applyButton);
        frame.add(updateButton);
        frame.add(deleteButton);
        frame.add(logoutButton);

        frame.setVisible(true);
    }
}