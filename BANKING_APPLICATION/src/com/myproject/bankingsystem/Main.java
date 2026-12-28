package BANKING_APPLICATION.src.com.myproject.bankingsystem;

import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

import static BANKING_APPLICATION.src.com.myproject.bankingsystem.LoginFunctionality.login;
import static BANKING_APPLICATION.src.com.myproject.bankingsystem.PasswordHashing.passwordHash;

public class Main {
    //declaring the final String values to do the connection
    private static final String URL_NAME = "jdbc:mysql://localhost:3306/banksystem";
    private static final String USER_NAME = "root";
    private static final String PASSWORD = "0616";
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

       /* This is for detecting and loading the driver but now in later version its automatically detected
          Class.forName(com.mysql.jdbc.Driver);*/

        //1. Creating a connection
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(URL_NAME, USER_NAME, PASSWORD);
            System.out.println("Connection established successfully");

            mainLoop:
            while (true) {
                System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-");
                System.out.println("Welcome to Banking Application");
                System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-");
                System.out.println("1. Login/Signup\n2. View Account Details");
                System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-");
                int choice;
                //Input validation
                while (true) {
                    try {
                        System.out.print("Enter the option to proceed: ");
                        choice = sc.nextInt();
                        sc.nextLine();
                        break;
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter only numbers !!");
                        sc.nextLine();
                    }
                }
                switch (choice) {
                    case 1:
                        //login(sc);
                        System.out.print("Enter the Username: ");
                        String userName = sc.nextLine();
                        System.out.print("Enter the password: ");
                        String password = sc.nextLine();
                        String hashPassword = passwordHash(password);
                        System.out.println(userName + "\n" + password + "\n" + hashPassword);
                        break;
                       // PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM ");
                }
                break mainLoop;


            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

