package com.example.fraud_alert_system;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter; // Import the LocalDateTime class
import java.util.UUID; // Import the DateTimeFormatter class

public class Transaction{
     private String transID;
     private String sDateTime;

     public Transaction(){
         LocalDateTime myDateObj = LocalDateTime.now();
          DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
          String formattedDate = myDateObj.format(myFormatObj);
          this.sDateTime = formattedDate;


          UUID id = UUID.randomUUID();
          this.transID = String.valueOf(id);

     }

     public String getDateTime(){
        return this.sDateTime;
     }

     public String getTransId(){
        return this.transID;
     }

    



}