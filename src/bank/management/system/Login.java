package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {
    JLabel heading, cno, pno;
    JTextField ctext;
    JPasswordField pass;
    JButton signup, clear, login;

    Login(){
        super("Bank Management System"); // Title of our project

        //add bank icon

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png")); // add icon path and store in i1.
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT); // Now Scaling image
        ImageIcon i3 = new ImageIcon(i2); // creating a ImageIcon
        JLabel image = new JLabel(i3); // JLabel is use to show image on page
        image.setBounds(350, 10, 100, 100); // set image size
        add(image); // add image

        // add card icon

        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2 = ii1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel iimage = new JLabel(ii3);
        iimage.setBounds(650, 350, 100, 100);
        add(iimage);

        // welcome text
        heading = new JLabel("WELCOME TO ATM"); // heading
        heading.setForeground(Color.white); // set font colour
        heading.setFont(new Font("AvantGrade", Font.BOLD, 40)); // set font name, size
        heading.setBounds(230, 125, 450, 40); // set size according to page
        add(heading);

        //Card number text
        cno = new JLabel("Card No :");
        cno.setForeground(Color.white);
        cno.setFont(new Font("Ralway", Font.BOLD, 28 ));
        cno.setBounds(150,200,300,30);
        add(cno);

        // Card number text field
        ctext = new JTextField(15);
        ctext.setFont(new Font("Arial", Font.BOLD,20));
        ctext.setBounds(300, 200, 300, 30);
        ctext.setLayout(null);
        add(ctext);

        // Pin Number text
        pno = new JLabel("PIN :");
        pno.setForeground(Color.white);
        pno.setFont(new Font("Ralway", Font.BOLD, 30));
        pno.setBounds(150,250,300,30);
        add(pno);

        // Pin number text field
        pass = new JPasswordField(15);
        pass.setFont(new Font("Arial", Font.BOLD, 30));
        pass.setBounds(300, 250, 300, 30);
        add(pass);

        //add Login button
        login = new JButton("Login");
        login.setFont(new Font("Arial", Font.BOLD, 20));
        login.setForeground(Color.black);
        login.setBounds(390, 300, 100, 30);
        login.addActionListener(this);
        add(login);

        // add Sign up button
        signup = new JButton("Sign Up");
        signup.setFont(new Font("Arial", Font.BOLD, 20));
        signup.setForeground(Color.black);
        signup.setBounds(300, 350, 120,30);
        signup.addActionListener(this);
        add(signup);

        //add clear button
        clear = new JButton("Clear");
        clear.setFont(new Font("Arial", Font.BOLD, 20));
        clear.setForeground(Color.black);
        clear.setBounds(470,350,120, 30);
        clear.addActionListener(this);
        add(clear);

        //add background
        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.jpg"));
        Image iii2 = iii1.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel iiimage = new JLabel(iii3);
        iiimage.setBounds(0,0, 850, 480);
        add(iiimage);

        setLayout(null); // remove all default border
        setSize(850, 480); // size of the page
        setLocation(425, 200); // set location -> to open page from center
        setVisible(true); // it is always in bottom otherwise our image will not show
    }

    @Override
    public void actionPerformed(ActionEvent E) {
        try {
            if (E.getSource() == login){

            } else if (E.getSource() == signup) {

            } else if (E.getSource() == clear) {
                ctext.setText("");
                pass.setText("");
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
