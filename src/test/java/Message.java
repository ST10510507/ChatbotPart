/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Student
 */

import com.mycompany.chatbot_project1.*;
    import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Message {
    // Attributes
    private String messageID;
    private String recipientCell;
    private String messageContent;
    private String messageHash;
    
    // Static tracker for total messages sent during runtime
    private static int totalMessagesSent = 0;

    // Constructor
    public Message(String messageID, String recipientCell, String messageContent) {
        this.messageID = messageID;
        this.recipientCell = recipientCell;
        this.messageContent = messageContent;
        this.messageHash = createMessageHash();
    }

    // 1. Check Message ID (Rubric: returns boolean, not more than 10 chars)
    public boolean checkMessageID() {
        return this.messageID != null && this.messageID.length() <= 10;
    }

    // Helper for Unit Test requirements of Message ID format
    public String getMessageIdStatus() {
        return "Message ID generated: " + this.messageID;
    }

    // 2. Check Recipient Cell (Rubric: max 10 chars, starts with a code)
    public String checkRecipientCell() {
        // Adjust length/prefix checks based on your specific regional formatting rules
        if (this.recipientCell != null && this.recipientCell.length() <= 12 && this.recipientCell.startsWith("+27")) {
            return "Cell phone number successfully captured.";
        } else if (this.recipientCell != null && this.recipientCell.length() == 10 && this.recipientCell.startsWith("0")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    // 3. Check Message Length (Required by Unit Tests screen)
    public String checkMessageLength() {
        if (this.messageContent.length() <= 250) {
            return "Message ready to send.";
        } else {
            int exceededBy = this.messageContent.length() - 250;
            return "Message exceeds 250 characters by " + exceededBy + "; please reduce the size.";
        }
    }

    // 4. Create Message Hash
    public String createMessageHash() {
        if (this.messageContent == null || this.messageContent.isEmpty()) {
            return "00:00:EMPTY";
        }
        // Example mock hash matching assignment visual style '00:00:HITONIGHT'
        String cleanContent = this.messageContent.replaceAll("\\s+", "").toUpperCase();
        String extract = cleanContent.length() > 9 ? cleanContent.substring(0, 9) : cleanContent;
        return "00:00:" + extract;
    }

    // 5. Custom defined storeMessage method (Saves cleanly to JSON line-by-line)
    public void storeMessage() {
        // Build a manual JSON string to guarantee compatibility across all IDE environments
        String jsonString = String.format(
            "{\"messageID\":\"%s\", \"recipientCell\":\"%s\", \"messageContent\":\"%s\", \"hash\":\"%s\"}",
            messageID, recipientCell, messageContent, messageHash
        );

        try (FileWriter file = new FileWriter("messages.json", true)) {
            file.write(jsonString + "\n");
            System.out.println("Successfully saved to messages.json");
        } catch (IOException e) {
            System.out.println("An error occurred while saving the JSON file.");
        }
    }

    // 6. Sent Message Selection Logic
    public String SentMessage() {
        Scanner menuInput = new Scanner(System.in);
        System.out.println("\nWhat would you like to do with this message?");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message");
        System.out.print("Select an option (1-3): ");
        
        int choice = menuInput.nextInt();
        
        if (choice == 1) {
            totalMessagesSent++;
            return "Message successfully sent.";
        } else if (choice == 2) {
            return "Press 0 to delete the message.";
        } else if (choice == 3) {
            // CRITICAL FIX: Actually execute the storage method here!
            storeMessage();
            totalMessagesSent++;
            return "Message successfully stored.";
        } {
            return "Invalid processing option selected.";
        }
    }

    // 7. Print Messages History from the JSON File
    public String printMessages() {
        StringBuilder history = new StringBuilder();
        history.append("\n=================== STORED MESSAGES HISTORY ===================\n");
        
        try (BufferedReader reader = new BufferedReader(new FileReader("messages.json"))) {
            String line;
            boolean hasRecords = false;
            while ((line = reader.readLine()) != null) {
                history.append(line).append("\n");
                hasRecords = true;
            }
            if (!hasRecords) {
                return "No tracking history found in messages.json.";
            }
        } catch (IOException e) {
            return "Could not retrieve message history. Ensure messages.json exists.";
        }
        return history.toString();
    }

    // 8. Return Total Messages Sent Counter
    public int returnTotalMessagess() {
        return totalMessagesSent;
    }

    Object getMessageIDStatus() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
}
