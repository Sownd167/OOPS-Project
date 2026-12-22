package BANKING_APPLICATION.src.com.myproject.bankingsystem;
import java.time.LocalDate;

/* A class which stores the information of the customer(user)*/
public class Customer {
    //class variables
    private final String userName;
    private String password;
    private int mobileNum;
    private String email;
    private final int idNum;
    private String residentialAddress;
    private String accountType;
    final String gender;
    private final int accountNumber;
    private final String customerId;
    int accountBalance;
    final LocalDate dateOfBirth;
    private String accountStatus;

    //constructor for initializing the final variables and later it wont be changed while non-final variables will also be here we can change through setter
    public Customer(String userName,int mobileNum,String email,int idNum,String residentialAddress,String accountType, String password,
                    String gender, int accountNumber, String customerId, int accountBalance,LocalDate dateOfBirth, String accountStatus){
            this.userName = userName;
            this.idNum = idNum;
            this.accountNumber = accountNumber;
            this.customerId = customerId;
            this.dateOfBirth = dateOfBirth;
            this.gender = gender;
            //non-final
            this.mobileNum = mobileNum;
            this.email = email;
            this.residentialAddress = residentialAddress;
            this.accountBalance = accountBalance;
            this.accountStatus = accountStatus;
            this.accountType = accountType;
            this.password = password;
    }

    //Getters
    public String getUserName(){return this.userName;}
    public int getMobileNum(){return this.mobileNum;}
    public String getEmail() { return this.email;}
    public int getIdNum() { return this.idNum;}
    public String getResidentialAddress() {return this.residentialAddress;}
    public String getAccountType() {return this.accountType;}
    public String getGender() { return this.gender;}
    public int getAccountNumber() {return this.accountNumber;}
    public String getCustomerId() {return this.customerId;}
    public int getAccountBalance() { return this.accountBalance;}
    public LocalDate getDateOfBirth() {return this.dateOfBirth;}
    public String getAccountStatus() {return this.accountStatus;}
    public String getPassword() {return this.password;}

    //Setters only for Non-final fields
    public void setMobileNum(int mobileNum){this.mobileNum = mobileNum;}
    public void setEmail(String email) {this.email = email;}
    public void setResidentialAddress(String residentialAddress){ this.residentialAddress = residentialAddress;}
    public void setAccountStatus(String accountStatus) {this.accountStatus = accountStatus;}
    public void setPassword(String password) {this.password = password;}
}
