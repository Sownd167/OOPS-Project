package BANKING_APPLICATION.src.com.myproject.bankingsystem;


public class AccountDetails {
    private String accountType;
    private final int accountNumber;
    int accountBalance;
    private String accountStatus;

    AccountDetails(String accountType, int accountNumber, int accountBalance, String accountStatus){
        this.accountType = accountType;
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
        this.accountStatus = accountStatus;
    }

    //getters
    public String getAccountType() {return this.accountType;}
    public int getAccountNumber() {return this.accountNumber;}
    public int getAccountBalance() { return this.accountBalance;}
    public String getAccountStatus() {return this.accountStatus;}

    //setters
    public void setAccountStatus(String accountStatus) {this.accountStatus = accountStatus;}
}
