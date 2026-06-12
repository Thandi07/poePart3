/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registrationandlogin1;

import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
/**
 *
 * @author thand
 */
public class messageoption {
    //arrays declare list
    static ArrayList<String>sentMessages=new ArrayList<>();
    static ArrayList<String>disregardedMessages=new ArrayList<>();
    static ArrayList<String>storedMessages=new ArrayList<>();
    static ArrayList<String>messageHashes=new ArrayList<>();
    static ArrayList<Integer>messageIDs=new ArrayList<>();
    static ArrayList<String>recipients=new ArrayList<>();
    
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
         
        //Message option
       boolean exitProgram =false;
       while(!exitProgram){
        System.out.println("\n--Welcome to the QuickChat--");
        
            System.out.println("1. Send messages");
            System.out.println("2. Show recent messages");
            System.out.println("3. Stored messages");
            System.out.println("4. Quit");
            System.out.print("Choose option: ");
            int choice= input.nextInt();
            input.nextLine();
            //String   
        String regex = "^\\+27[0-9]{9}$";
        String recipient = null;
        String[] words;
        String firstWord;
        String lastWord;
        String firstTwoDigits;
        String messageHash = null;
        int option;
        String lastname = null;
        String firstname = null;
        
        switch (choice) {
            case 1:
                //ask how many message they would like to send
                System.out.print("How many messages would you like to send ? ");
                int numOfMessages = input.nextInt();
                input.nextLine();
                //FOR loop for messages
                for(int i =1; i <= numOfMessages; i++){
                    int messageID = (int)(10 + Math.random()*90);
                    System.out.print("enter your message: " + i + ":");
                    String message= input.nextLine();
                    
                    do{
                        
                        System.out.println("Enter Recipient : ");
                        
                        recipient = input.nextLine();
                        if (!recipient.matches(regex)){
                            System.out.println("Recipient number is invalid,number should not be more than 10 digits and must have a country code");
                        }
                    }  while(!recipient.matches(regex));
                    
                    
                    
                    //condition for less than 250 characters
                    if (message.length()<=250){
                        System.out.println("Message sent: "+ message);
                        
                        //split message into words
                        words= message.split(" ");
                        //first word of the message and the last
                        firstWord = words[0];
                        lastWord = words[words.length -1];
                        //take first two digit from recipient
                        firstTwoDigits = recipient.substring(1,3);
                        //messageID
                        System.out.println("Message ID: "+messageID);
                        messageIDs.add(messageID);
                        //hash message
                        
                        messageHash= firstTwoDigits + ":" + i + ":" + firstWord + " " + lastWord ;
                        
                        System.out.println("Message Hash: " + messageHash.toUpperCase());
                        messageHashes.add(messageHash.toUpperCase());
                        recipients.add(recipient);
                    }else{
                        System.out.println("Please enter a message of less than 250 characters.");
                    }
                    // Menu loop
                    
             boolean validChoice = false;

            while (!validChoice) {

                System.out.println(
                "\n--Choose one of the following--");

                System.out.println(
                        "1. Send Message");

                System.out.println(
                        "2. Disregard Message");

                System.out.println(
                        "3. Save Message");

                System.out.print(
                        "Enter choice: ");

                option = input.nextInt();
                input.nextLine();

                switch (option) {

                    case 1:
                        sentMessages.add(message);
                        System.out.println("Message successfully sent");

                        validChoice = true;
                        break;

                    case 2:
                        disregardedMessages.add(message);
                        System.out.println("Message deleted");

                        validChoice = true;
                        break;

                    case 3:
                        storedMessages.add(message);
                        
                        saveMessageToFile(messageID,messageHash,recipient,message);
                        System.out.println("Message successfully saved");

                        validChoice = true;
                        break;

                    default:

                        System.out.println("Invalid option. Try again.");
                }
            }
        }
        
        break;

    case 2:

        System.out.println("Still under development");

        break;
    case 3:
        boolean back = false;
         System.out.println("Stored Messages");
         System.out.println("\n------------");
         while(!back){
             
         System.out.println("\n---STORED MESSAGES MENU----");
         System.out.println("1. Display all stored messages");
         System.out.println("2. Display longest message");
         System.out.println("3. Search by message ID");
         System.out.println("4. Search for messages by recipient");
         System.out.println("5. Delete message using hash message");
         System.out.println("6. Display report with full details");
         System.out.println("7. Return to main menu");
         
         System.out.print("Choose option: ");
         int option3=input.nextInt();
         input.nextLine();
         
         switch(option3){
             
        //1. display all messages
             case 1:
             if (storedMessages.isEmpty()){
                 System.out.println("No messages stored");
             }else{  
              for(int i = 0; i < storedMessages.size(); i++){
            System.out.println("Sender: "+ firstname + " "+ lastname);
            System.out.println("Recipient: "+recipients.get(i));
             System.out.println("\n------------");
        }
             }
          break;
         //2.Display longest message
          case 2:
         String longest=" ";
         for (String msg : storedMessages){
         if (msg.length()> longest.length()){
         longest=msg;
         }
         }
         System.out.println("Longest message : "+longest);
         break;
         //3. Search by message ID
          case 3:
          System.out.print("Enter message ID: ");
          int searchID=input.nextInt();
          input.nextLine();
          
          boolean foundID = false;
          for(int i = 0; i < messageIDs.size(); i++) {
          if (messageIDs.get(i) == searchID) {
          System.out.println("Recipient: " + recipients.get(i));
          System.out.println("Message: " + storedMessages.get(i));
          foundID = true;
          }
          }
         if(!foundID){
             System.out.println("Meessage ID not found");
            }
         break;
         //4.Search for message by recipient
          case 4:
           
         System.out.print("Enter Recipient : ");
         String searchRec =input.nextLine();
         
         boolean foundRec = false;
        for(int i=0; i < recipients.size();i++){
        if (recipients.get(i).equals(searchRec)) {
        System.out.println("Message: " + storedMessages.get(i));
        foundRec = true;
        }
         }    
        if(!foundRec){
            System.out.println("No messages found for this recipient.");
        }
         break;
         //5. delete message using message hash 
          case 5:
        System.out.print("Enter message hash :");
         String hash= input.nextLine();
         
         boolean deleted = false;
        for (int i = 0; i < messageHashes.size(); i++) {
        if (messageHashes.get(i).equals(hash)) {
             
             storedMessages.remove(i);
             messageHashes.remove(i);
             messageIDs.remove(i);
             recipients.remove(i);
             
        System.out.println("Message deleted successfully");
        deleted = true;
        break;
         }
          }
        if(!deleted){
            System.out.println("Hash is not found.");
        }
         break;
         //6. Display full report
          case 6:
        System.out.println("Full report");
        for(int i = 0; i < storedMessages.size(); i++){
            System.out.println("ID:"+messageIDs.get(i));
            System.out.println("Recipient: "+recipients.get(i));
            System.out.println("Hash:"+messageHashes.get(i));
            System.out.println("Message:"+storedMessages.get(i));
             System.out.println("\n------------");
        }
        break;
         //7.return to main menu
          case 7:
          back = true;
          break;
         
          default:
              System.out.println("Invalid option. Try again");
         }
         }
         break;
    case 4:

        System.exit(0);
        break;

    default:

        System.out.println("Invalid menu option.");
        }
    }
    }
     public static void saveMessageToFile(int messageID, String messageHash, String recipient, String message) {
    try {
        FileWriter fw = new FileWriter("messages.txt", true); // true = append mode
        PrintWriter pw = new PrintWriter(fw);

        pw.println("Message ID: " + messageID);
        pw.println("Message Hash: " + messageHash);
        pw.println("Recipient: " + recipient);
        pw.println("Message: " + message);
        pw.println("-----------------------");

        pw.close();
        System.out.println("Message saved to file successfully!");
    } catch (IOException e) {
        System.out.println("Error saving message: " + e.getMessage());
    }
     }
}