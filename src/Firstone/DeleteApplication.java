package Firstone;

import javax.swing.*;
//import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteApplication {

    JFrame frame;
    JLabel appLabel;
    JTextField appField;
    JButton deleteButton;

    public DeleteApplication() {
        frame = new JFrame("Delete Application");
        frame.setSize(600, 500);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        appLabel = new JLabel("Enter Application No to Delete:");
        appLabel.setBounds(50, 40, 200, 25);
        frame.add(appLabel);

        appField = new JTextField();
        appField.setBounds(230, 40, 100, 25);
        frame.add(appField);

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(140, 90, 100, 30);
        frame.add(deleteButton);

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteApplication();
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private void deleteApplication() {
        try {
            int appNo = Integer.parseInt(appField.getText());

            int confirm = JOptionPane.showConfirmDialog(frame, "Are you sure you want to delete this application?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/online_course", "root", "1234");
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM applications WHERE application_number = ?");
            stmt.setInt(1, appNo);

            int i = stmt.executeUpdate();
            if (i > 0) {
                JOptionPane.showMessageDialog(frame, "Application deleted successfully.");
            } else {
                JOptionPane.showMessageDialog(frame, "Application not found.");
            }

            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
        }
    }
}