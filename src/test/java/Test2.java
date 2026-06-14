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
public class Test2 {
    
   @Test
    public void testLongestMessage() {
        MessageSystem sys = new MessageSystem();
        // Setup mock data for the test
        sys.storedMessages[0] = "Short";
        sys.storedMessages[1] = "This is the longest message in the test";
        
        String result = sys.getLongestMessage();
        assertEquals("This is the longest message in the test", result);
    }

    @Test
    public void testDeleteByHash() {
        MessageSystem sys = new MessageSystem();
        sys.storedMessages[0] = "Message 1";
        sys.messageHashes[0] = "hash123";
        
        sys.deleteByHash("hash123");
        assertNotEquals("Message 1", sys.storedMessages[0]);
    }
    
}
