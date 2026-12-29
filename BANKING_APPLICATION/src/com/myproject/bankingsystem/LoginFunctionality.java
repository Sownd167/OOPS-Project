package BANKING_APPLICATION.src.com.myproject.bankingsystem;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;


import static BANKING_APPLICATION.src.com.myproject.bankingsystem.DatabaseConnectivity.credentialsCheck;
import static BANKING_APPLICATION.src.com.myproject.bankingsystem.PasswordHashing.passwordHash;

public class LoginFunctionality {
    static Scanner sc = new Scanner(System.in);
    static String userName = null;
    static String password = null;
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final List<DateTimeFormatter> Date_Formats = Arrays.asList(
            DateTimeFormatter.ofPattern("dd-MM-yyyy"),
            DateTimeFormatter.ofPattern("MM-dd-yyyy"),
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("dd/MM/yyyy"),
            DateTimeFormatter.ofPattern("MM/dd/yyyy"),
            DateTimeFormatter.ofPattern("yyyy/MM/dd")
    );

    public static void login() {
        System.out.print("Enter the Username: ");
        userName = sc.nextLine();
        System.out.print("Enter the password: ");
        password = sc.nextLine();
        //String hashPassword = passwordHash(password);
        credentialsCheck(userName);
    }

    public static Customer signup() {
        System.out.println("Welcome to our BANK !!!");
        System.out.print("Please enter the Username: ");
        userName = sc.nextLine();
        System.out.print("Please enter the password: ");
        password = sc.nextLine();
        String mobileNum = null;
        String email = null;
        String idNum = null;

        while (true) {
            System.out.print("Enter your mobile number: ");
            mobileNum = sc.nextLine();
            if (isValidMobilenumer(mobileNum)) {
                break;
            }
            System.out.println("Please enter valid mobile number");
        }
        while (true) {
            System.out.print("Enter your email: ");
            email = sc.nextLine();
            if (isValidEmailid(email)) {
                break;
            }
            System.out.println("Please enter valid Email id");
        }
        while (true) {
            System.out.print("Please enter your 12-digit ID Number (starting with 0): ");
            idNum = sc.nextLine();
            if (isValidIdNum(idNum)) {
                break;
            }
            System.out.println("Please enter valid Id Number");
        }
        System.out.print("Enter your Residential Address: ");
        String residentialAddress = sc.nextLine();
        System.out.print("Enter your Gender: ");
        String gender = sc.nextLine();
        String customerId = customerIdGenerator();
        LocalDate dateOfBirth = null;

        while (dateOfBirth == null){
            try {
                System.out.print("Enter your DateofBirth: ");
                String dateString = sc.nextLine();
                dateOfBirth = dateparse(dateString);
            } catch (DateTimeParseException e) {
                System.out.println("Please enter a valid date");
            }
        }
        Customer customer = new Customer(userName, mobileNum, email, idNum, residentialAddress, passwordHash(password), gender,customerId,dateOfBirth );
        return customer;
    }

    //validation for Mobile number
    public static boolean isValidMobilenumer(String mobileNum) {
        String pattern = "^[6-9][0-9]{9}$";
        return mobileNum.matches(pattern);
    }

    //validation for email id
    public static boolean isValidEmailid(String email) {
        String pattern = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return email.matches(pattern);
    }

    //validation for id number
    public static boolean isValidIdNum(String idNum) {
        return idNum.matches("0\\d{11}");
    }

    //customerId generation
    public static String customerIdGenerator(){
        StringBuilder custId = new StringBuilder();
        for(int i=0;i<16;i++){
            custId.append(RANDOM.nextInt(10));
        }
        return custId.toString();
    }

    //formatting-user date of birth input to standard format
    public static LocalDate dateparse(String date) throws DateTimeParseException {
        String inputdate = date.trim();
        for(DateTimeFormatter formats: Date_Formats){
            try{
                return LocalDate.parse(inputdate, formats);
            }
            catch(DateTimeParseException e){
                //if one fails , continue to next one until it reaches the end of the list
            }
        }
        throw new DateTimeParseException("Invalid Date Format",inputdate,1);
    }
}
