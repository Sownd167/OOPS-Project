package BANKING_APPLICATION.src.com.myproject.bankingsystem;
import java.time.LocalDate;

/* A class which stores the information of the customer(user)*/
public class Customer {
    //class variables
    private final String userName;
    private String password;
    private String mobileNum;
    private String email;
    private final String idNum;
    private String residentialAddress;
    final String gender;
    private final String customerId;
    final LocalDate dateOfBirth;

    //constructor for initializing the final variables and later it wont be changed while non-final variables will also be here we can change through setter
    public Customer(String userName,String mobileNum,String email,String idNum,String residentialAddress, String password,
                    String gender, String customerId,LocalDate dateOfBirth){
            this.userName = userName;
            this.idNum = idNum;
            this.customerId = customerId;
            this.dateOfBirth = dateOfBirth;
            this.gender = gender;
            //non-final
            this.mobileNum = mobileNum;
            this.email = email;
            this.residentialAddress = residentialAddress;
            this.password = password;
    }

    //Getters
    public String getUserName(){return this.userName;}
    public String getMobileNum(){return this.mobileNum;}
    public String getEmail() { return this.email;}
    public String getIdNum() { return this.idNum;}
    public String getResidentialAddress() {return this.residentialAddress;}

    public String getGender() { return this.gender;}

    public String getCustomerId() {return this.customerId;}

    public String getDateOfBirth() {return this.dateOfBirth.toString();}

    public String getPassword() {return this.password;}

    //Setters only for Non-final fields
    public void setMobileNum(String mobileNum){this.mobileNum = mobileNum;}
    public void setEmail(String email) {this.email = email;}
    public void setResidentialAddress(String residentialAddress){ this.residentialAddress = residentialAddress;}
    public void setPassword(String password) {this.password = password;}
}
