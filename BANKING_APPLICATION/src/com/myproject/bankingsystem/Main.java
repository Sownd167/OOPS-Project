package BANKING_APPLICATION.src.com.myproject.bankingsystem;

import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

import static BANKING_APPLICATION.src.com.myproject.bankingsystem.LoginFunctionality.login;
import static BANKING_APPLICATION.src.com.myproject.bankingsystem.PasswordHashing.passwordHash;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
            mainLoop:
            while (true) {
                System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-");
                System.out.println("          Banking Application              ");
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
                        login();
                        break;
                }
                break mainLoop;

            }

    }
}

