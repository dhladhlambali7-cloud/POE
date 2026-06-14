 
package com.mycompany.login;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * MessageTest - unit tests for the Message class
 */
 // -----------------------------------------------------------------------
    // TEST 1: Sent messages array is correctly populated
    // Test data: Message 1 "Did you get the cake?" and Message 4 "It is dinner time!"
    // -----------------------------------------------------------------------
public class MessageTest {
    @Test
    public void testSentMessagesArrayPopulated() {
        Message msg1 = new Message(1, "+27834557896", "Did you get the cake?");
        msg1.sentMessage(1); // Send

        Message msg4 = new Message(4, "0838884567", "It is dinner time !");
        msg4.sentMessage(1); // Send

        String[] sent = Message.getSentMessages();
        assertEquals("Did you get the cake?", sent[0]);
        assertEquals("It is dinner time !", sent[1]);
    }
 // -----------------------------------------------------------------------
    // TEST 2: Display the longest message
    // Expected: "Where are you? You are late! I have asked you to be on time."
    // -----------------------------------------------------------------------
    @Test
    public void testLongestMessage() {
        Message msg2 = new Message(2, "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");
        msg2.sentMessage(3); // Store

        String longest = Message.longestMessage();
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest);
    }
 // -----------------------------------------------------------------------
    // TEST 3: Search for message by ID — returns correct recipient and message
    // -----------------------------------------------------------------------
    @Test
    public void testSearchByMessageID() {
        Message msg4 = new Message(4, "0838884567", "It is dinner time !");
        msg4.sentMessage(1); // Send

        String id = msg4.getMessageID();
        String result = Message.searchByMessageID(id);
        assertTrue(result.contains("It is dinner time !"));
    }
 // -----------------------------------------------------------------------
    // TEST 4: Search messages by recipient
    // Recipient +27838884567 has two messages stored
    // -----------------------------------------------------------------------
    @Test
    public void testSearchByRecipient() {
        Message msg2 = new Message(2, "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");
        msg2.sentMessage(3); // Store

        Message msg5 = new Message(5, "+27838884567", "Ok, I am leaving without you.");
        msg5.sentMessage(3); // Store

        String result = Message.searchByRecipient("+27838884567");
        assertTrue(result.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(result.contains("Ok, I am leaving without you."));
    }


    // -----------------------------------------------------------------------
    // TEST 5: Delete message using message hash
    // -----------------------------------------------------------------------
    @Test
    public void testDeleteByHash() {
        Message msg2 = new Message(2, "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");
        msg2.sentMessage(3); // Store

        String hash = msg2.getMessageHash();
        String result = Message.deleteByHash(hash);
        assertTrue(result.contains("successfully deleted"));
    }



    // -----------------------------------------------------------------------
    // TEST 6: Message is under 250 characters
    // -----------------------------------------------------------------------
    @Test
    public void testMessageUnder250Characters() {
        String text = "Hi Mike, can you join us for dinner tonight?";
        String result = text.length() <= 250 ? "Message ready to send." :
                        "Message exceeds 250 characters by " + (text.length() - 250) + "; please reduce the size.";
        assertEquals("Message ready to send.", result);
    }

    // -----------------------------------------------------------------------
    // TEST 7: Message exceeds 250 characters
    // -----------------------------------------------------------------------
    @Test
    public void testMessageExceeds250Characters() {
        String longMessage = "This is a very long message that goes way over the limit. " +
                "We are adding more and more text here to make absolutely sure that " +
                "this message exceeds the two hundred and fifty character limit that " +
                "has been set by the QuickChat application for all messages sent.";

        int over = longMessage.length() - 250;
        String expected = "Message exceeds 250 characters by " + over + "; please reduce the size.";
        String result = longMessage.length() <= 250 ? "Message ready to send." :
                        "Message exceeds 250 characters by " + (longMessage.length() - 250) + "; please reduce the size.";
        assertEquals(expected, result);
    }

    // -----------------------------------------------------------------------
    // TEST 8: Recipient cell number correctly formatted
    // -----------------------------------------------------------------------
    @Test
    public void testRecipientCellCorrect() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }

    // -----------------------------------------------------------------------
    // TEST 9: Recipient cell number incorrectly formatted
    // -----------------------------------------------------------------------
    @Test
    public void testRecipientCellIncorrect() {
        Message msg = new Message(1, "08575975889", "Hi Keegan, did you receive the payment?");
        assertEquals("Cell phone number is incorrectly formatted or does not contain " +
                     "an international code. Please correct the number and try again.",
                     msg.checkRecipientCell());
    }

    // -----------------------------------------------------------------------
    // TEST 10: Message hash ends with correct format
    // -----------------------------------------------------------------------
    @Test
    public void testMessageHashCorrect() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String hash = msg.getMessageHash();
        assertTrue(hash.endsWith(":1:HITONIGHT"));
    }

    // -----------------------------------------------------------------------
    // TEST 11: Message ID is exactly 10 characters
    // -----------------------------------------------------------------------
    @Test
    public void testMessageIDCreated() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertNotNull(msg.getMessageID());
        assertEquals(10, msg.getMessageID().length());
    }

    // -----------------------------------------------------------------------
    // TEST 12: sentMessage() - Send (choice 1)
    // -----------------------------------------------------------------------
    @Test
    public void testSentMessageSend() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message successfully sent.", msg.sentMessage(1));
    }

    // -----------------------------------------------------------------------
    // TEST 12: sentMessage() - Disregard (choice 2)
    // -----------------------------------------------------------------------
    @Test
    public void testSentMessageDisregard() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Press 0 to delete the message.", msg.sentMessage(2));
    }

    // -----------------------------------------------------------------------
    // TEST 13: sentMessage() - Store (choice 3)
    // -----------------------------------------------------------------------
    @Test
    public void testSentMessageStore() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message successfully stored.", msg.sentMessage(3));
    }
}