
package com.mycompany.login;


import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Message class - handles sending messages in QuickChat
 */
public class Message {

    // Variables that store each message's details
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;
    private String messageHash;

    // Shared list that stores ALL sent messages (static = shared across all objects)
    private static ArrayList<String> sentMessages = new ArrayList<>();

    // Counts total messages sent
    private static int totalMessagesSent = 0;

    // -----------------------------------------------------------------------
    // CONSTRUCTOR
    // -----------------------------------------------------------------------
    public Message(int messageNumber, String recipient, String messageText) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
    }

    // -----------------------------------------------------------------------
    // Generates a random 10-digit ID
    // -----------------------------------------------------------------------
    private String generateMessageID() {
        Random random = new Random();
        StringBuilder id = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            id.append(random.nextInt(10));
        }
        return id.toString();
    }

    // -----------------------------------------------------------------------
    // METHOD 1: checkMessageID()
    // Returns true if message ID is 10 or fewer characters
    // -----------------------------------------------------------------------
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // -----------------------------------------------------------------------
    // METHOD 2: checkRecipientCell()
    // Checks if recipient number has international code and correct length
    // ATTRIBUTION: Regex adapted from https://www.baeldung.com/java-regex-phone-number
    // -----------------------------------------------------------------------
    public String checkRecipientCell() {
        String regex = "\\+[0-9]{1,3}[0-9]{6,10}";
        if (recipient.matches(regex)) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain " +
                   "an international code. Please correct the number and try again.";
        }
    }

    // -----------------------------------------------------------------------
    // METHOD 3: createMessageHash()
    // Format: first 2 digits of ID : messageNumber : FIRSTWORDLASTWORD
    // Example: 00:0:HITONIGHT
    // -----------------------------------------------------------------------
    public String createMessageHash() {
        // Get first 2 characters of the message ID
        String first2 = messageID.substring(0, 2);

        // Split message into words
        String[] words = messageText.trim().split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        // Remove punctuation from last word
        lastWord = lastWord.replaceAll("[^a-zA-Z0-9]", "");

        // Build and return hash in ALL CAPS
        String hash = first2 + ":" + messageNumber + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    // -----------------------------------------------------------------------
    // METHOD 4: sentMessage()
    // 1 = Send, 2 = Disregard, 3 = Store
    // -----------------------------------------------------------------------
    public String sentMessage(int choice) {
        switch (choice) {
            case 1:
                totalMessagesSent++;
                sentMessages.add(printMessages());
                return "Message successfully sent.";
            case 2:
                return "Press 0 to delete the message.";
            case 3:
                return "Message successfully stored.";
            default:
                return "Invalid option. Please choose 1, 2, or 3.";
        }
    }

    // -----------------------------------------------------------------------
    // METHOD 5: printMessages()
    // Returns full message details as a String
    // -----------------------------------------------------------------------
    public String printMessages() {
        return "Message ID: " + messageID + "\n" +
               "Message Hash: " + messageHash + "\n" +
               "Recipient: " + recipient + "\n" +
               "Message: " + messageText;
    }

    // -----------------------------------------------------------------------
    // METHOD 6: returnTotalMessages()
    // Returns total number of messages sent
    // -----------------------------------------------------------------------
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    // -----------------------------------------------------------------------
    // Displays all sent messages
    // -----------------------------------------------------------------------
    public static void displayAllSentMessages() {
        if (sentMessages.isEmpty()) {
            System.out.println("No messages have been sent yet.");
        } else {
            System.out.println("\n========== ALL SENT MESSAGES ==========");
            for (int i = 0; i < sentMessages.size(); i++) {
                System.out.println("\n--- Message " + (i + 1) + " ---");
                System.out.println(sentMessages.get(i));
            }
        }
    }

    // Getters used by tests
    public String getMessageHash() {
        return messageHash;
    }

    public String getMessageID() {
        return messageID;
    }
}