package Firstone;
import java.awt.*;
import java.awt.Font;
import javax.swing.*;

public class HomePage 
{
    JFrame frame;
    JButton registerBtn, loginBtn;

    public HomePage()
    {
        frame = new JFrame("Home Page");
        frame.setSize(1280, 620);
        frame.setLayout(null);
        
        
        JLabel heading= new JLabel(" KSM Computer Coaching Center  ");
        heading.setBounds(380, 50, 1500, 40);
        frame.add(heading);
        heading.setFont(new Font("Garamond",Font.BOLD,35));
        
        JLabel heading2= new JLabel("  “The people who are crazy enough to think they can change the world are the ones who do.” ");
        heading2.setBounds(260, 90, 5000, 40);
        frame.add(heading2);
        heading2.setFont(new Font("Garamond",Font.BOLD,19));
        
        
        
        JLabel title = new JLabel("Online Course Registration");
        title.setBounds(410, 250, 500, 40);
        frame.add(title);
        title.setFont(new Font("Garamond",Font.BOLD,35));
        
        JLabel r = new JLabel("If you are new Register first & then Login ");
        frame.add(r);
        r.setBounds(430, 330, 500, 25);
        r.setFont(new Font("Garamond",Font.BOLD,20));

        registerBtn = new JButton("Register ");
        registerBtn.setBounds(430, 380, 150, 30);
        frame.add(registerBtn);
        registerBtn.setFont(new Font("Garamond",Font.BOLD,17));
       
        registerBtn.setBackground(new Color(0,0,240));
        registerBtn.setForeground(Color.black);



        loginBtn = new JButton("Login");
        loginBtn.setBounds(630, 380, 150, 30);
        frame.add(loginBtn);
        loginBtn.setFont(new Font("Garamond",Font.BOLD,18));
        loginBtn.setBackground(new Color(0,240,0));
        loginBtn.setForeground(Color.black);


        registerBtn.addActionListener(e -> new RegisterPage());
        loginBtn.addActionListener(e -> new LoginPage());
//
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new HomePage();
    }
}