/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Student
 */
import com.mycompany.chatbot_project1.*;
import java.util.Arrays;
public class MessageSystem {
    public String[] sentMessages = new String[100];
    public String[] disregardedMessages = new String[100];
    public String[] storedMessages = new String[100];
    public String[] messageHashes = new String[100];
    public String[] messageIDs = new String[100];
    
    private int countStored = 0;

   
    public void loadMessagesFromJson(String filePath) {
        
        System.out.println("Reading JSON file: " + filePath);
        
    }

    //Display sender/recipient of all stored messages
    public void displayStoredDetails() {
        for (int i = 0; i < countStored; i++) {
            System.out.println("Message: " + storedMessages[i] + " | ID: " + messageIDs[i]);
        }
    }

    //Display the longest stored message
    public String getLongestMessage() {
        String longest = "";
        for (int i = 0; i < countStored; i++) {
            if (storedMessages[i].length() > longest.length()) {
                longest = storedMessages[i];
            }
        }
        return longest;
    }

    // Search by Message ID
    public String searchByMessageID(String id) {
        for (int i = 0; i < countStored; i++) {
            if (messageIDs[i].equals(id)) {
                return storedMessages[i];
            }
        }
        return "Not Found";
    }

    // Search for recipient messages
    public void searchByRecipient(String recipient) {
        // Implementation logic to find messages associated with recipient
    }

    //  Delete message using hash
    public void deleteByHash(String hash) {
        for (int i = 0; i < countStored; i++) {
            if (messageHashes[i].equals(hash)) {
           
                for (int j = i; j < countStored - 1; j++) {
                    storedMessages[j] = storedMessages[j + 1];
                    messageHashes[j] = messageHashes[j + 1];
                    messageIDs[j] = messageIDs[j + 1];
                }
                countStored--;
                System.out.println("Message successfully deleted.");
                return;
            }
        }
    }
    
}
