package com.example.fraud_alert_system;
import java.util.Scanner;

import com.example.fraud_alert_system.TransactionType.transType;

public class Main {


    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome JP Morgan Chase");
        
        BankAccount account = new BankAccount("Dhanush",500.0);
        TransactionType trans = new TransactionType(account);
        


        //Enums from transactionType
        transType deposit = transType.DEPOSIT;
        transType withdraw = transType.WITHDRAWAL;
        transType transfer = transType.TRANSFER;
        transType balance = transType.BALANCES;

        while (true) { 
            Transaction ids = new Transaction(); // Added this method inside so the UUID gets generated to each transaction
            //If this method is added out then the transaction id stays constant

    
            System.out.println("1. Deposit");
            System.out.println("2. Withdrawal");
            System.out.println("3. Account Balance");
            System.out.println("4. Transfer");
            System.out.println("Choose an Option Below");
            int userInput = scan.nextInt();

            
        switch(userInput){
            case 1:
                System.out.println("Transaction ID: " + ids.getTransId());
                System.out.println("Type: " + deposit);
                System.out.println("Enter the amount you would like Deposit?");
                double amount = scan.nextDouble();
                trans.cxDeposit(amount);
                System.out.println("\nDate: " + ids.getDateTime());
                break;
            case 2:
                System.out.println("Transaction ID: " + ids.getTransId());
                System.out.println("Type: " + withdraw);
                System.out.println("Enter the amount you would like Withdraw?");
                double withdrawn = scan.nextDouble();
                trans.cxWithdrawal(withdrawn);
                System.out.println("\nDate: " + ids.getDateTime());
                break;
            case 3:
                System.out.println("Transaction ID: " + ids.getTransId());
                System.out.println("Type: " + balance);
                System.out.print(account.getAccountBalance());
                System.out.println("\nDate: " + ids.getDateTime());
                break;
            case 4:
                System.out.println("Transaction ID: " + ids.getTransId());
                System.out.println("Type: " + transfer);
                System.out.print(account.getAccountBalance());
                 //TO DO
                System.out.println("\nDate: " + ids.getDateTime());
                break;
            
        default:
            throw new IllegalArgumentException("Error! You have entered an incorrect option");
            }

            System.out.println();
        }    
    }
}