package BANKING_APPLICATION.src.com.myproject.bankingsystem;

import java.sql.*;

public class Main {
    //declaring the final String values to do the connection
    private static final String URL_NAME = "jdbc:mysql://localhost:3306/banksystem";
    private static final String USER_NAME = "root";
    private static final String PASSWORD = "your_password";

    public static void main(String[] args) {

       /* This is for detecting and loading the driver but now in later version its automatically detected
          Class.forName(com.mysql.jdbc.Driver);*/

        //1. Creating a connection
        //This is about getting the column names of a particular table
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(URL_NAME, USER_NAME, PASSWORD);
            System.out.println("Connection established successfully");
//          connection.close();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("Select * from bankdata;");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
