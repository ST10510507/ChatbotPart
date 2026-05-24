/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatbot_project1;

/**
 *
 * @author Student
 */

    import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class Message {
     String messageID,recipientCell,messageContent,messageHash;
    private static int totalMessagesSent = 0;
    private static String allSentMessages = "";
  public boolean checkMessageID() {
        if (messageID!= null && messageID.length() <= 10) {
            return true;
        }
        return false;
    }
  public String checkRecipientCell() {
    
  
    if (recipientCell!= null && recipientCell.length() <= 10 && recipientCell.startsWith("0")) {
        return "Valid"; 
    } else {
        return "Invalid"; 
    }
}
  public String createMessageHash() {
    
    // Get the first 3 characters of the messageID
    String part1 = messageID.substring(0, 3);
    
    // Get the last 3 characters of the recipientCell
    String part2 = recipientCell.substring(recipientCell.length() - 3);
    
    // Combine them with an underscore and make it all uppercase letters
    String finalHash = part1 + "_" + part2;
    return finalHash.toUpperCase();
}
  public void storeMessage() {
    
 
    String jsonString = "{\n" +
            "  \"messageID\": \"" + messageID + "\",\n" +
            "  \"recipientCell\": \"" + recipientCell + "\",\n" +
            "  \"messageHash\": \"" + messageHash + "\",\n" +
            "  \"content\": \"" + messageContent + "\"\n" +
            "}";
    
    
    try (FileWriter file = new FileWriter("messages.json", true)) {
        file.write(jsonString + "\n");
        System.out.println("Successfully saved to messages.json");
    } 
    catch (IOException e) {
       
        System.out.println("An error occurred while saving the JSON file.");
    }
    
    
}
  public String SentMessage() {
    // Set up the Scanner to read user typing from the console
    Scanner keyboard = new Scanner(System.in);
    
    // Display the options menu nicely to the student console
    System.out.println("\n--- Message Options ---");
    System.out.println("1. Send Message");
    System.out.println("2. Store Message");
    System.out.println("3. Disregard Message");
    System.out.print("Choose an option (1-3): ");
    
   
    int choice = keyboard.nextInt();
    
   
    if (choice == 1) {
        return "Message Sent Successfully.";
    } 
    else if (choice == 2) {
        storeMessage();   
        return "Message stored successfully.";
       
    } 
    else {
        return "Message Disregarded.";
    }
   
}
  public String printMessages() {
    
    if (allSentMessages.equals("")) {
        return "No messages have been sent yet.";
    }else{
    
   
    return allSentMessages;
    }
}
 public int returnTotalMessagess() {
    return totalMessagesSent;
} 
 
 public Message(String pID, String pCell, String pContent) {
        messageID = pID;
        recipientCell = pCell;
        messageContent = pContent;
        
        
        if (pID != null && pID.length() >= 3 && pCell != null && pCell.length() >= 3) {
            messageHash = createMessageHash();
        } else {
            messageHash = "EMPTY_HASH";
        }
    }

  
    public Message() {
        messageID = "";
        recipientCell = "";
        messageContent = "";
        messageHash = "";
    }
    
}
