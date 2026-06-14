/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
 import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class test1 {
    
   
public class MessageTest {

    @Test
    public void testMessageLengthSuccess() {
        // Test within 250 character limit
        Message msg = new Message("M001", "0821234567", "Hello World");
        assertEquals("Message ready to send.", msg.checkMessageLength());
    }

    @Test
    public void testMessageLengthFailure() {
        // Generate content exceeding 250 characters to test exact mathematical remainder text
        StringBuilder longContent = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            longContent.append("A");
        }
        Message msg = new Message("M002", "0821234567", longContent.toString());
        assertEquals("Message exceeds 250 characters by 10; please reduce the size.", msg.checkMessageLength());
    }

    @Test
    public void testRecipientNumberSuccess() {
        // Test properly formatted cell options
        Message msg1 = new Message("M003", "0821234567", "Test Content");
        Message msg2 = new Message("M004", "+27821234567", "Test Content");
        
        assertEquals("Cell phone number successfully captured.", msg1.checkRecipientCell());
        assertEquals("Cell phone number successfully captured.", msg2.checkRecipientCell());
    }

    @Test
    public void testRecipientNumberFailure() {
        // Test invalid/short inputs
        Message msg = new Message("M005", "12345", "Test Content");
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", msg.checkRecipientCell());
    }

    @Test
    public void testMessageHashCorrect() {
        // Verification matching Test Case 1 specification ("HI TONIGHT" -> "00:00:HITONIGHT")
        Message msg = new Message("M006", "0821234567", "HI TONIGHT");
        assertEquals("00:00:HITONIGHT", msg.createMessageHash());
        
        // Loop test covering a sequence of sample message data variants as requested
        String[] testContents = {"ONE", "TWO", "THREE"};
        String[] expectedHashes = {"00:00:ONE", "00:00:TWO", "00:00:THREE"};
        
        for (int i = 0; i < testContents.length; i++) {
            Message loopMsg = new Message("ID", "0821234567", testContents[i]);
            assertEquals(expectedHashes[i], loopMsg.createMessageHash());
        }
    }

    @Test
    public void testMessageIDIsCreated() {
        Message msg = new Message("MSG101", "0821234567", "Content");
        assertEquals("Message ID generated: MSG101", msg.getMessageIDStatus());
        assertTrue(msg.checkMessageID());
    }

    @Test
    public void testMessageSentOptions() {
        // Save the default system input stream reference
        InputStream originalIn = System.in;

        try {
            // Test Data 1: User selects option '1' (Send Message)
            System.setIn(new ByteArrayInputStream("1\n".getBytes()));
            Message msg1 = new Message("M01", "0821234567", "Content");
            assertEquals("Message successfully sent.", msg1.SentMessage());

            // Test Data 2: User selects option '2' (Disregard Message)
            System.setIn(new ByteArrayInputStream("2\n".getBytes()));
            Message msg2 = new Message("M02", "0821234567", "Content");
            assertEquals("Press 0 to delete the message.", msg2.SentMessage());

            // Test Data 3: User selects option '3' (Store Message)
            System.setIn(new ByteArrayInputStream("3\n".getBytes()));
            Message msg3 = new Message("M03", "0821234567", "Content");
            assertEquals("Message successfully stored.", msg3.SentMessage());
            
        } finally {
            // Restore original input stream processing safely
            System.setIn(originalIn);
        }
    }
}
    
}
