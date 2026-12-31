package BANKING_APPLICATION.src.com.myproject.bankingsystem;

import java.sql.*;

import static BANKING_APPLICATION.src.com.myproject.bankingsystem.LoginFunctionality.login;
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
            connection = DriverManager.getConnection(URL_NAME, USER_NAME, PASSWORD);
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM CREDENTIALS WHERE USERNAME = ?");
            preparedStatement.setString(1, userName);
            ResultSet rs = preparedStatement.executeQuery();

            //Login validation if the user exists
            if (rs.next()) {
                System.out.println("User exists !!");
                //login();
            }

            //Signup for new users
            else {
                System.out.println("--User doesn't exist redirecting to Signup--");
                Customer customer = signup();
                String user = customer.getUserName();
                String password = customer.getPassword();
                //INSERTING DATA into CREDENTIALS TABLE
                PreparedStatement ps = connection.prepareStatement("INSERT INTO CREDENTIALS (Username,password) VALUES (?,?)");
                //INSERTING DATA into CUSTOMER DATA TABLE
                PreparedStatement ps1 = connection.prepareStatement("INSERT INTO CUSTOMERDATA (Mobilenum,Email,Username,Idnum,Residentialaddress,Gender,CustomerId,DateofBirth) VALUES (?,?,?,?,?,?,?,?)");
                //VALUES FOR CREDENTIALS TABLE
                ps.setString(1, user);
                ps.setString(2, password);
                //VALUES FOR CUSTOMER DATA TABLE
                ps1.setString(1, customer.getMobileNum());
                ps1.setString(2, customer.getEmail());
                ps1.setString(3, customer.getUserName());
                ps1.setString(4, customer.getIdNum());
                ps1.setString(5, customer.getResidentialAddress());
                ps1.setString(6, customer.getGender());
                ps1.setString(7, customer.getCustomerId());
                ps1.setString(8, customer.getDateOfBirth());
                //it runs INSERT, UPDATE and DELETE queries and returns how many rows were affected
                int res = ps.executeUpdate();
                if (res > 0) {
                    System.out.println("Record inserted successfully for Credentials !");
                }
                int res1 = ps1.executeUpdate();
                if(res1 > 0){
                    System.out.println("Record inserted successfully for Customer data !");
                }

            }
            connection.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    //2. Method to add the ACCOUNT and BANK DETAILS

}
