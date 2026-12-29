package BANKING_APPLICATION.src.com.myproject.bankingsystem;

import java.sql.*;

import static BANKING_APPLICATION.src.com.myproject.bankingsystem.LoginFunctionality.signup;

public class DatabaseConnectivity {
    private static final String URL_NAME = "jdbc:mysql://localhost:3306/banksystem";
    private static final String USER_NAME = "root";
    private static final String PASSWORD = "your_password";

    /* This is for detecting and loading the driver but now in later version its automatically detected
         Class.forName(com.mysql.jdbc.Driver);*/
    static Connection connection = null;

    //1. Method to check whether its Login/Signup
    public static void credentialsCheck(String userName) {
        try {
            connection = DriverManager.getConnection(URL_NAME,USER_NAME,PASSWORD);
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM CREDENTIALS WHERE USERNAME = ?");
            preparedStatement.setString(1,userName);
            ResultSet rs = preparedStatement.executeQuery();

            //Login validation if the user exists
            if(rs.next()){
                System.out.println("User exists !!");
            }

            //Signup for new users
            else{
                System.out.println("--User doesn't exist redirecting to Signup--");
                Customer customer = signup();
            }
            connection.close();
        }catch(SQLException e){
            System.out.println(e);
        }
    }

}
