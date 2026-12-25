package BANKING_APPLICATION.src.com.myproject.bankingsystem;

public class Bank {
    //class variables
    private final String bankName;
    private final String IFSC;
    private String bankAddress;
    private String branchName;


    //constructor
    public Bank(String bankName, String IFSC, String bankAddress, String branchName){
        this.bankName = bankName;
        this.IFSC = IFSC;
        this.bankAddress = bankAddress;
        this.branchName = branchName;
    }
    //getters
    public String getBankName(){return this.bankName;}
    public String getIFSC() {return this.IFSC;}
    public String getBankAddress() {return this.bankAddress;}
    public String getBranchName() {return this.branchName;}


    //setters
    public void setBankAddress(String bankAddress){this.bankAddress = bankAddress;}
    public void setBranchName(String branchName){this.branchName = branchName;}
}
