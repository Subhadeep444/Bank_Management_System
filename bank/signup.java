package bank;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.*;

import com.toedter.calendar.JDateChooser;  //use to import calendar **


public class signup extends JFrame implements ActionListener {

    JTextField textName , textFname , textEmail , textAdd , textCity , textPin , textState; // for text fields

    JButton next;
    JRadioButton r1,r2,m1,m2,m3;  // for buttons
    JDateChooser dateChooser;            //** calendar

    Random ran = new Random();            // used to creat random no
    long first4 = (ran.nextLong() % 9000L) +1000L;
    String first = " " + Math.abs(first4);

  

    signup(){

      
        super("APPLICATION FROM");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25,10,100,100);
        add(image);
//Form
        JLabel lable1 = new JLabel("APPLICATION FROM NO : "+ first); //creat JLable
        lable1.setBounds(160,20,600,40);
        lable1.setFont(new Font("Raleway",Font.BOLD,38));
        add(lable1);
        
        JLabel lable2 = new JLabel("Page 1");
        lable2.setBounds(340,70,600,30);
        lable2.setFont(new Font("Raleway",Font.BOLD,22));
        add(lable2);

        JLabel lable3 = new JLabel("Personal Details");
        lable3.setBounds(290,90,600,30);
        lable3.setFont(new Font("Raleway",Font.BOLD,22));
        add(lable3);
//name
        JLabel lablename = new JLabel("Name :");
        lablename.setBounds(100,190,100,30);
        lablename.setFont(new Font("Raleway", Font.BOLD,20));
        add(lablename);

        textName = new JTextField();
        textName.setFont(new Font("Raleway",Font.BOLD,14));
        textName.setBounds(300,190,400,30);
        add(textName);
// father name 
        JLabel lableFname = new JLabel("Father Name :");
        lableFname.setBounds(100,240,200,30);
        lableFname.setFont(new Font("Raleway", Font.BOLD,20));
        add(lableFname );

        textFname = new JTextField();
        textFname.setFont(new Font("Raleway",Font.BOLD,14));
        textFname.setBounds(300,240,400,30);
        add(textFname);
// Birth of date
        JLabel DOB = new JLabel("Date Of Birth :"); //BOD
        DOB.setBounds(100,340,200,30);
        DOB.setFont(new Font("Raleway", Font.BOLD,20));
        add(DOB);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(300,340,400,30);
        add(dateChooser);
// Gender
        JLabel lableGender = new JLabel("Gender :");
        lableGender.setBounds(100,290,200,30);
        lableGender.setFont(new Font("Raleway", Font.BOLD,20));
        add(lableGender);

        r1 = new JRadioButton("Male");
        r1.setBackground(new Color(222,255,228));
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        r1.setBounds(300,290,60,30);
        add(r1);

        r2 = new JRadioButton("Female");
        r2.setBackground(new Color(222,255,228));
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        r2.setBounds(450,290,90,30);
        add(r2);

        ButtonGroup bG= new ButtonGroup();  // button grouped 
        bG.add(r1);
        bG.add(r2);
// Email Address
        JLabel labEmail = new JLabel("Email Address :");
        labEmail.setBounds(100,390,200,30);
        labEmail.setFont(new Font("Raleway", Font.BOLD,20));
        add(labEmail );

        textEmail = new JTextField();   // email text fild
        textEmail.setFont(new Font("Raleway",Font.BOLD,14));
        textEmail.setBounds(300,390,400,30);
        add(textEmail);
// Marital ststus
        JLabel lableMs= new JLabel("Marital Status :");
        lableMs.setBounds(100,440,200,30);
        lableMs.setFont(new Font("Raleway", Font.BOLD,20));
        add(lableMs );

        m1 = new JRadioButton("Married");
        m1.setBackground(new Color(222,255,228));
        m1.setFont(new Font("Raleway",Font.BOLD,14)); //exception
        m1.setBounds(300,440,100,30);
        add(m1);

        m2 = new JRadioButton("Unmarried");
        m2.setBackground(new Color(222,255,228));
        m2.setFont(new Font("Raleway",Font.BOLD,14));
        m2.setBounds(450,440,100,30);
        add(m2);

        m3 = new JRadioButton("Other");
        m3.setBackground(new Color(222,255,228));
        m3.setFont(new Font("Raleway",Font.BOLD,14));
        m3.setBounds(635,440,100,30);
        add(m3);

        ButtonGroup buttonMs= new ButtonGroup();  // button grouped 
        buttonMs.add(m1);
        buttonMs.add(m2);
        buttonMs.add(m3);


       
//Adress
        JLabel lableAdd= new JLabel("Address :");
        lableAdd.setBounds(100,490,200,30);
        lableAdd.setFont(new Font("Raleway", Font.BOLD,20));
        add(lableAdd );

        textAdd = new JTextField();   // email text fild
        textAdd.setFont(new Font("Raleway",Font.BOLD,14));
        textAdd.setBounds(300,490,400,30);
        add(textAdd);
//City
        JLabel lableCity= new JLabel("City :");
        lableCity.setBounds(100,540,200,30);
        lableCity.setFont(new Font("Raleway", Font.BOLD,20));
        add(lableCity );

        textCity = new JTextField();   // email text fild
        textCity.setFont(new Font("Raleway",Font.BOLD,14));
        textCity.setBounds(300,540,400,30);
        add(textCity);
// Pin Code
        JLabel lablePin= new JLabel("Pin Code :");
        lablePin.setBounds(100,590,200,30);
        lablePin.setFont(new Font("Raleway", Font.BOLD,20));
        add(lablePin );

        textPin = new JTextField();   // email text fild
        textPin.setFont(new Font("Raleway",Font.BOLD,14));
        textPin.setBounds(300,590,400,30);
        add(textPin);
//State
        JLabel lableState= new JLabel("State :");
        lableState.setBounds(100,640,200,30);
        lableState.setFont(new Font("Raleway", Font.BOLD,20));
        add(lableState );

        textState = new JTextField();   // email text fild
        textState.setFont(new Font("Raleway",Font.BOLD,14));
        textState.setBounds(300,640,400,30);
        add(textState);
//next button
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Relaway",Font.BOLD,14));
        next.setBounds(620,710,80,30);
        next.addActionListener(this);
        add(next);




        getContentPane().setBackground(new Color(222,255,228));
        setLayout(null);
        setSize(850,800);
        setLocation(360,40);
        setVisible(true);

    }
    @Override //connect the data with mysql
    public void actionPerformed(ActionEvent e) {
        // its for get deta //
        String formno = first;
        String name = textName.getText();
        String fname = textFname.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();

        String gender = null; // 1st null
        if(r1.isSelected()){     // is selected m/f
                gender="Male";
        }else if(r2.isSelected()){
                gender="Female";
        }
        String email = textEmail.getText();

        String ms = null;
        if (m1.isSelected()) {
                ms = "Marred";
        }else if (m2.isSelected()) {
                ms = "Unmarred";
        }else if (m3.isSelected()) {
                ms = "Other";
        }
        String address = textAdd.getText();
        String city = textCity.getText();
        String pin = textPin.getText();
        String state = textState.getText();

        try {
                if(textName.getText().equals("")){
                        JOptionPane.showMessageDialog(null, "fill the all fields");
                }else{
                        Conn con1= new Conn();
                        String q = "insert into signup values('"+formno+"', '"+name+"', '"+fname+"','"+dob+"','"+gender+"','"+email+"','"+ms+"','"+address+"','"+city+"','"+pin+"','"+state+"')"; //its store in table
                        con1.statement.executeUpdate(q); // input value in table "executeUpgrade"
                        new signup2(formno); // to open new page
                        setVisible(false); // to stop signup1
                }
        } catch (Exception E) {
                E.printStackTrace();
        }

    }
    public static void main(String[] args) {
        
        new signup( );

    }
}