package Firstone;


import javax.swing.*;
import java.awt.*;

public class LogoutFrame {
    JFrame frame;

    public void showLogout() {
        frame = new JFrame("Logout");
        frame.setSize(400, 200);
        frame.setLayout(null);

        JLabel lbl = new JLabel("Logout Done Successfully!");
        lbl.setFont(new Font("Times New Roman", Font.BOLD, 18));
        lbl.setBounds(80, 50, 300, 30);
        frame.add(lbl);

        JButton btnClose = new JButton("Close");
        btnClose.setBounds(150, 100, 100, 30);
        frame.add(btnClose);

        btnClose.addActionListener(e -> {
            frame.dispose();  // close the frame
            System.exit(0);   // close the program
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}