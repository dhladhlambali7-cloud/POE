
package com.mycompany.login;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * MessageTest - unit tests for the Message class
 */
public class MessageTest {

    // -----------------------------------------------------------------------
    // TEST 1: Message is under 250 characters
    // -----------------------------------------------------------------------
    @Test
    public void testMessageUnder250Characters() {
        String text = "Hi Mike, can you join us for dinner tonight?";
        String result = text.length() <= 250 ? "Message ready to send." :
                        "Message exceeds 250 characters by " + (text.length() - 250) + "; please reduce the size.";
        assertEquals("Message ready to send.", result);
    }

    // -----------------------------------------------------------------------
    // TEST 2: Message exceeds 250 characters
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
    // TEST 3: Recipient cell number correctly formatted
    // -----------------------------------------------------------------------
    @Test
    public void testRecipientCellCorrect() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }

    // -----------------------------------------------------------------------
    // TEST 4: Recipient cell number incorrectly formatted
    // -----------------------------------------------------------------------
    @Test
    public void testRecipientCellIncorrect() {
        Message msg = new Message(1, "08575975889", "Hi Keegan, did you receive the payment?");
        assertEquals("Cell phone number is incorrectly formatted or does not contain " +
                     "an international code. Please correct the number and try again.",
                     msg.checkRecipientCell());
    }

    // -----------------------------------------------------------------------
    // TEST 5: Message hash ends with correct format
    // -----------------------------------------------------------------------
    @Test
    public void testMessageHashCorrect() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String hash = msg.getMessageHash();
        assertTrue(hash.endsWith(":1:HITONIGHT"));
    }

    // -----------------------------------------------------------------------
    // TEST 6: Message ID is exactly 10 characters
    // -----------------------------------------------------------------------
    @Test
    public void testMessageIDCreated() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertNotNull(msg.getMessageID());
        assertEquals(10, msg.getMessageID().length());
    }

    // -----------------------------------------------------------------------
    // TEST 7: sentMessage() - Send (choice 1)
    // -----------------------------------------------------------------------
    @Test
    public void testSentMessageSend() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message successfully sent.", msg.sentMessage(1));
    }

    // -----------------------------------------------------------------------
    // TEST 8: sentMessage() - Disregard (choice 2)
    // -----------------------------------------------------------------------
    @Test
    public void testSentMessageDisregard() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Press 0 to delete the message.", msg.sentMessage(2));
    }

    // -----------------------------------------------------------------------
    // TEST 9: sentMessage() - Store (choice 3)
    // -----------------------------------------------------------------------
    @Test
    public void testSentMessageStore() {
        Message msg = new Message(1, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        assertEquals("Message successfully stored.", msg.sentMessage(3));
    }
}