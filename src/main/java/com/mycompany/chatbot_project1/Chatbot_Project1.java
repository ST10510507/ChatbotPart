/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatbot_project1;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Chatbot_Project1 {

    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
    Login auth = new Login();

    System.out.println("--- Registration ---");

 
    String phone = "";
    boolean validPhone = false;
    while (!validPhone) {
        System.out.print("Enter your Phone Number: ");
        phone = scanner.nextLine();
        if (auth.checkCellPhoneNumber(phone)) {
            System.out.println("Phone number captured successfully.");
            validPhone = true;
        } else {
            System.out.println("Phone number is incorrectly formatted. Please try again.");
        }
    }
    String u = "";
    String p = "";
    boolean registered = false;
    while (!registered) {
        System.out.print("Enter username: ");
        u = scanner.nextLine();
        System.out.print("Enter password: ");
        p = scanner.nextLine();

        String registrationStatus = auth.registerUser(u, p);
        System.out.println(registrationStatus);

   
        if (registrationStatus.contains("successfully")) {
            registered = true;
        } else {
            System.out.println("Please modify your credentials to meet requirements.");
        }
    }
    System.out.println("\n--- Login ---");
    boolean loginSuccessful = false;
    while (!loginSuccessful) {
        System.out.print("Username: ");
        String logU = scanner.nextLine();
        System.out.print("Password: ");
        String logP = scanner.nextLine();

        loginSuccessful = auth.loginUser(logU, logP);
        System.out.println(auth.returnLoginStatus(loginSuccessful, "Wanga", "Mulovhedzi"));

        if (!loginSuccessful) {
            System.out.println("Please try logging in again.");
        }
    }
      Scanner input =new Scanner(System.in);
      System.out.println("=========================================");
        System.out.println("  WELCOME TO THE MESSAGE MANAGEMENT SYSTEM ");
        System.out.println("=========================================");

        
        boolean keepRunning = true;
        while (keepRunning) {
            
            // Displaying the main numeric menu (1-3)
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Process a Batch of Messages");
            System.out.println("2. Print All Sent Messages History");
            System.out.println("3. Exit Application");
            System.out.print("Select a menu option: ");
            
            int menuChoice = input.nextInt();
            input.nextLine(); 
            
            if (menuChoice == 1) {
                
                System.out.print("\nHow many messages do you want to enter in this batch? ");
                int totalBatchCount = input.nextInt();
                input.nextLine(); 
                
                for (int i = 1; i <= totalBatchCount; i++) {
                    System.out.println("\n--- Entering Message #" + i + " ---");
                    
                    System.out.print("Enter Message ID: ");
                    String id = input.nextLine();
                    
                    System.out.print("Enter Recipient Cell Number: ");
                    String cell = input.nextLine();
                    
                    System.out.print("Enter Message Content text: ");
                    String content = input.nextLine();
                    
                    
                   Message currentMessage = new Message(id, cell, content);

System.out.println("-> ID Validation Check: " + currentMessage.checkMessageID() + " (" + currentMessage.getMessageIdStatus() + ")");
System.out.println("-> Cell Status Check: " + currentMessage.checkRecipientCell());
System.out.println("-> Length Validation Check: " + currentMessage.checkMessageLength());
System.out.println("-> Automatically Generated Hash: " + currentMessage.createMessageHash());


String processResult = currentMessage.SentMessage();
System.out.println("Status: " + processResult);
                }
                
            } else if (menuChoice == 2) {
                
                Message tempPointer = new Message("", "", "");
                System.out.println("\n--- SENT MESSAGES LOG ---");
                System.out.println(tempPointer.printMessages());
                System.out.println("Total Tally Count: " + tempPointer.returnTotalMessagess());
                
            } else if (menuChoice == 3) {
                
                System.out.println("\nThank you for using the system. Goodbye!");
                keepRunning = false;
                
            } else {
                System.out.println("Invalid choice selection! Please enter a number between 1 and 3.");
            }
        }
        
        input.close();
    
    scanner.close();
    MessageSystem system = new MessageSystem();
      
        
        while(true) {
            System.out.println("1. Sent Messages | 2. Disregarded | 3. Stored Messages (New Option) | 4. Exit");
            int choice = scanner.nextInt();
            
            if (choice == 3) {
                System.out.println("a. Display all | b. Longest Message | c. Search ID | e. Delete");
            
            }
        }
    }
    }
    
