package bank;


import java.sql.*;


public class Conn {

    Connection connection;
    java.sql.Statement statement;
    
    public Conn(){   //constructor 
        try {
            connection=DriverManager.getConnection( "jdbc:mysql://localhost:3306/banksystem","root","jeet@123"); //pass: jeet@123
            statement = connection.createStatement();
        } catch (Exception e) {

        }

    }
}
