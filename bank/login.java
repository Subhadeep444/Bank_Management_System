package bank;

import java.awt.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.*;

public class login extends JFrame implements ActionListener{
    JLabel lable1, lable2,  lable3;
    JTextField textField2;
    JPasswordField passwordField3; 

    String formno;

    JButton button1,button2,button3;
    login(String formno){ // constructor
        super("Bank Management System");

        this.formno = formno;
        
        // bank pic
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350,10,100,100);
        add(image);

        //pay pic
        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2 = ii1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel iimage = new JLabel(ii3);
        iimage.setBounds(630,350,100,100);
        add(iimage);
        
        //1st text
        lable1 = new JLabel("WELCOME TO ATM");
        lable1.setForeground(Color.WHITE);
        lable1.setFont(new Font("AvantGarde", Font.BOLD, 38));
        lable1.setBounds(230, 125, 450, 40);
        add(lable1);

        //2nd text
        lable2 = new JLabel("Card No:");
        lable2.setForeground(Color.WHITE);
        lable2.setFont(new Font("Ralway", Font.BOLD, 28));
        lable2.setBounds(170,190,375,30);
        add(lable2);

        //textField for card no:
        textField2 = new JTextField(15);
        textField2.setBounds(325,190,230,30);
        textField2.setFont(new Font("Arial",Font.BOLD,14));
        add(textField2);

        //3rd text
        lable3 = new JLabel("PIN:");
        lable3.setForeground(Color.WHITE);
        lable3.setFont(new Font("Ralway", Font.BOLD, 28));
        lable3.setBounds(170,250,375,30);
        add(lable3);

        //password Field for PIN:
        passwordField3 = new JPasswordField(15);
        passwordField3.setBounds(325,250,230,30);
        passwordField3.setFont(new Font("Arial",Font.BOLD,14));
        add(passwordField3);

        //buttons

        button1 = new JButton("SIGN IN");
        button1.setFont(new Font("Arial",Font.BOLD,14));
        button1.setForeground(Color.white);
        button1.setBackground(Color.BLACK);
        button1.setBounds(325, 300, 100, 30);
        button1.addActionListener(this);  // add ar opor AC.LI lagabi
        add(button1);

        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Arial",Font.BOLD,14));
        button2.setForeground(Color.white);
        button2.setBackground(Color.BLACK);
        button2.setBounds(455, 300, 100, 30);
        button2.addActionListener(this);
        add(button2);

        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Arial",Font.BOLD,14));
        button3.setForeground(Color.white);
        button3.setBackground(Color.BLACK);
        button3.setBounds(325, 350, 230, 30);
        button3.addActionListener(this);
        add(button3);



        //baground pic
        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image iii2 = iii1.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel image3 = new JLabel(iii3);
        image3.setBounds(0,0,850,480);
        add(image3);

        setLayout(null);  // setLayout na dile defalt kaj hobe
        setSize(850,480);  //set ar opore write kor ki6u show koranor jonno
        setLocation(370,200);  // kotha diye page tha khulbe setar jonno
        setUndecorated(true);
        setVisible(true);  // visible koranor true korte hoi , amnite faulse take

    }

    
    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            if(e.getSource()==button1){
                Conn c = new Conn();
                String cardno =textField2.getText();
                String pin = passwordField3.getText();
                String q = "select * from login where card_number = '"+cardno+"' and  pin = '"+pin+"'";
                ResultSet resultSet = c.statement.executeQuery(q);

                if (resultSet.next()) {
                    setVisible(false);
                    new main_Class(pin);
                    
                }else {
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
                }


            }else if(e.getSource()==button2){
                textField2.setText("");
                passwordField3.setText("");

            }else if(e.getSource()==button3){

                new signup();
                setVisible(false);
            }
            
        } catch (Exception E) {
            
            E.printStackTrace();
        }
        
    }
    public static void main(String[] args) {
        
        new login(""); // object creat

    }
    
}
