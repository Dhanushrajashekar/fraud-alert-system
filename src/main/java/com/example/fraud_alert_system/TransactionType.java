package com.example.fraud_alert_system;


public class TransactionType {

    
    private BankAccount bankAccount; // Calling the BankAccount Reference here as it has a constructor

    public enum transType{
        DEPOSIT,
        WITHDRAWAL,
        TRANSFER,
        BALANCES;
    }

    public TransactionType(BankAccount bankAccount){      //Creating a Constructor for the Bank Account to keep it private
        this.bankAccount = bankAccount;

    }

    public void cxDeposit(double amount){
         double currentBalance = bankAccount.getAccountBalance(); 
         double updatedBal = currentBalance + amount;
         bankAccount.setDeposit(updatedBal);
         System.out.println("Deposited $" + amount);
    }

     public void cxWithdrawal(double amount){
         double currentBalance = bankAccount.getAccountBalance(); 
         if(currentBalance>amount){
            double updatedBal = currentBalance - amount;
            bankAccount.setWithdrawal(updatedBal);
            System.out.println("Withdrawal $:" + amount);
         }else {
             System.out.println("You are low on Balance! Please add some cash to make Withdral");

         }
    }
    
}
