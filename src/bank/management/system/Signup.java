package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {
    JTextField name, fName, email, add, city, pin, state;

    JDateChooser calender;
    JRadioButton r1, r2, r3,m1, m2, m3;
    JButton next;



    Random ran = new Random();
    long num = ran.nextLong(9000);
    String num1 = " " + Math.abs(num);


    Signup(){
        super("Application Form");




        // Add Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50,10,100,100);
        add(image);

        // Add Heading
        JLabel label1 = new JLabel("APPLICATION FORM NO : "+num1);
        label1.setFont(new Font("Raleway",Font.BOLD,35)); // font size
        label1.setBounds(190, 15,600,40); //
        add(label1);

        JLabel label2 = new JLabel("Page 1");
        label2.setFont(new Font("Ralway", Font.BOLD, 25));
        label2.setBounds(350,40,600,65);
        add(label2);

        JLabel label3 = new JLabel("Personal Detail");
        label3.setFont(new Font("Ralway", Font.BOLD, 25));
        label3.setBounds(300,62,600,65);
        add(label3);

        // Add textfied
        JLabel labelname = new JLabel("Name :");
        labelname.setFont(new Font("Raleway", Font.BOLD, 20));
        labelname.setBounds(100, 150, 200, 30);
//        labelname.setForeground(Color.white);
        add(labelname);

        name = new JTextField();
        name.setFont(new Font("Raleway", Font.PLAIN, 15));
        name.setBounds(300,150,400,30);
        add(name);

        JLabel labelfName = new JLabel("Father's Name :");
        labelfName.setFont(new Font("Raleway", Font.BOLD,20));
        labelfName.setBounds(100,200,200, 30);
        add(labelfName);

        fName = new JTextField();
        fName.setFont(new Font("Raleway", Font.PLAIN, 15));
        fName.setBounds(300, 200, 400,30);
        add(fName);

        JLabel DOB = new JLabel("Date of Birth :");
        DOB.setFont(new Font("Raleway", Font.BOLD,20));
        DOB.setBounds(100,300,200, 30);
        add(DOB);

        calender = new JDateChooser();
        calender.setForeground(new Color(105,150,105));
        calender.setBounds(300, 300, 400,30);
        add(calender);

        JLabel labelG = new JLabel("Gende :");
        labelG.setFont(new Font("Raleway", Font.BOLD, 20));
        labelG.setBounds(100,250,200,30);
        add(labelG);

        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Raleway", Font.BOLD, 15));
        r1.setBackground(new Color(81,145,124));
        r1.setBounds(300,250,90,30);
        add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Raleway", Font.BOLD, 15));
        r2.setBackground(new Color(81,145,124));
        r2.setBounds(440,250,90,30);
        add(r2);

        r3 = new JRadioButton("Other");
        r3.setFont(new Font("Raleway", Font.BOLD, 15));
        r3.setBounds(600,250,90,30);
        r3.setBackground(new Color(81,145,124));
        add(r3);

        // Group Radio button
        ButtonGroup btngroup = new ButtonGroup();
        btngroup.add(r1);
        btngroup.add(r2);
        btngroup.add(r3);

        JLabel labelEmail = new JLabel("Email address");
        labelEmail.setFont(new Font("Raleway", Font.BOLD, 20));
        labelEmail.setBounds(100,350,200, 30);
        add(labelEmail);

        email = new JTextField();
        email.setFont(new Font("Raleway", Font.PLAIN, 15));
        email.setBounds(300, 350, 400,30);
        add(email);

        JLabel labelM = new JLabel("Merital Status :");
        labelM.setFont(new Font("Raleway", Font.BOLD, 20));
        labelM.setBounds(100,400,200,30);
        add(labelM);

        m1 = new JRadioButton("Married");
        m1.setFont(new Font("Raleway", Font.BOLD, 15));
        m1.setBackground(new Color(81,145,124));
        m1.setBounds(300,400,90,30);
        add(m1);

        m2 = new JRadioButton("Unmarried");
        m2.setFont(new Font("Raleway", Font.BOLD, 15));
        m2.setBackground(new Color(81,145,124));
        m2.setBounds(440,400,120,30);
        add(m2);

        // Group Radio button
        ButtonGroup btngroup1 = new ButtonGroup();
        btngroup1.add(m1);
        btngroup1.add(m2);

        JLabel labeladd = new JLabel("Address :");
        labeladd.setFont(new Font("Raleway", Font.BOLD, 20));
        labeladd.setBounds(100,450,200, 30);
        add(labeladd);

        add = new JTextField();
        add.setFont(new Font("Raleway", Font.PLAIN, 15));
        add.setBounds(300, 450, 400,30);
        add(add);

        JLabel labelstate = new JLabel("State :");
        labelstate.setFont(new Font("Raleway", Font.BOLD, 20));
        labelstate.setBounds(100,500,200, 30);
        add(labelstate);

        state = new JTextField();
        state.setFont(new Font("Raleway", Font.PLAIN, 15));
        state.setBounds(300, 500, 400,30);
        add(state);

        JLabel labelcity = new JLabel("City :");
        labelcity.setFont(new Font("Raleway", Font.BOLD, 20));
        labelcity.setBounds(100,550,200, 30);
        add(labelcity);

        city = new JTextField();
        city.setFont(new Font("Raleway", Font.PLAIN, 15));
        city.setBounds(300, 550, 400,30);
        add(city);

        JLabel labelpin = new JLabel("Pin Code :");
        labelpin.setFont(new Font("Raleway", Font.BOLD, 20));
        labelpin.setBounds(100,600,200, 30);
        add(labelpin);

        pin = new JTextField();
        pin.setFont(new Font("Raleway", Font.PLAIN, 15));
        pin.setBounds(300, 600, 400,30);
        add(pin);

        next = new JButton("Next >>");
        next.setFont(new Font("Arial", Font.BOLD, 20));
        next.setForeground(Color.black);
        next.setBounds(580, 650, 120,30);
        next.addActionListener(this);
        add(next);


        setSize(850,750);
        getContentPane().setBackground(new Color(81,145,124));
        setLocation(360,40);
        setLayout(null);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    public static void main(String[] args) {
        new Signup();
    }
}
