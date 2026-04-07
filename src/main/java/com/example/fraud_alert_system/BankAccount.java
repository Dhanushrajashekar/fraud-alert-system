package com.example.fraud_alert_system;
import java.security.SecureRandom;;


public class BankAccount {
    
    private String accountHolderName;
    private  String sortCode;
    private String  accountNumber;
    private double accountBalance;


    /*Calling Classes */
    Transaction trans = new Transaction();
    


    // Constructor with validation (same as your setters)
    public BankAccount(String accountHolderName, double accountBalance) {

        // Validate name (from setAccountName logic)
        if (accountHolderName == null) {
            throw new IllegalArgumentException("Error! name cannot be null");
        }
        if (accountHolderName.isEmpty()) {
            throw new IllegalArgumentException("Name Field cannot be empty");
        }
        if (accountHolderName.length() < 2) {
            throw new IllegalArgumentException("Name should be greater than 2 characters");
        }
        this.accountHolderName = accountHolderName;

        // Validate balance (from setDeposit logic, assuming non-negative)
        if (accountBalance < 0) {
            throw new IllegalArgumentException("Account balance cannot be negative");
        }
        this.accountBalance = accountBalance;
    }


   /*Generates Random Account Number for the user*/ 
   public  String generateAccountNumber() {
    SecureRandom random = new SecureRandom();
    int number = random.nextInt(100000000); // 0 to 99999999
    return this.accountNumber = String.format("%08d", number);  // always 8 digits with leading zeros
}

   /*Generates Random Sort Code for the user*/ 
public String generateSortCode() {
    SecureRandom random = new SecureRandom();
    int number = random.nextInt(1000000); // 0 to 99999999
    return this.sortCode = String.format("%06d", number);  // always 8 digits with leading zeros
}


     /*Getter*/
    public String getAccountHolderName(){
        return this.accountHolderName;
    }

    public String getSortCode(){
        return this.sortCode = generateSortCode();
    }

    public String  getAccountNumber(){
        return this.accountNumber = generateAccountNumber();
    }

    public double getAccountBalance(){
        return this.accountBalance;
    }




    /*Setter */
    public void setDeposit(double  amount){
        this.accountBalance = amount;
        
    }

    public void setWithdrawal(double amount){
        this.accountBalance = amount;
    }


    public void setAccountName(String accName){
        if(accName == null){
            System.out.println("Error! name cannot be null");
            return;
        }

        if(accName.isEmpty()){
            System.out.println("Name Field cannot be empty");
            return;
        }

        if(accName.length()<2){
            System.out.println("Name should be greater than 2 Character");
            return;
        }

        this.accountHolderName = accName;
    }


    //Returning the output
    @Override
    public String toString(){
        return  "Account Created: " + getAccountHolderName() +
                "\nSort Code: " + getSortCode() + 
                "\nAccount Number: " + getAccountNumber() + 
                "\nBalance: " + "$" + getAccountBalance();
    }
}
