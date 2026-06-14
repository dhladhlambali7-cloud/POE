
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
    private String flag;//"sent", "stored", or "Disregarded"
    
    //--------------------------------------------------------------------------
    //BASIC ARRAYS to store all messages (max 100 messages)
    //Static means they are shared  across all Message Objects
    //--------------------------------------------------------------------------
    
    private static String[] sentMessages = new String[100];
    private static String[] disregardedMessages = new String[100];
    private static String[] storedMessages = new String[100];
    private static String[] messageHashes = new String[100];
    private static String[] messageIDs = new String[100];
    private static String[] recipients = new String[100];
    private static String[] messageTexts = new String[100];
    

    
    //Counters to track how many items are in each array 
    private static int sentCount = 0;
    private static int disregardedCount =0;
    private static int storedCount = 0;
    private static int totalCount =0;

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
            return "Cell phone number successfully c"
                    + "captured.";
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
                // save to sent arrays 
                flag = "Sent";
                sentMessages[sentCount] = messageText;
                messageHashes[totalCount] = messageHash;
                messageIDs[totalCount] = messageID;
                recipients[totalCount] = recipient;
                messageTexts[totalCount] = messageText;
                sentCount++;
                totalCount++;
                return "Message successfully sent.";
                
            case 2:
                //save to disregarded array
                flag = "Disregarded";
                disregardedMessages[disregardedCount] = messageText;
                disregardedCount++;
                return "Press 0 to delete the message.";
                
            case 3:
                //savebto stored arrays
                flag = "Stored";
                storedMessages[storedCount] = messageText;
                messageHashes[totalCount] = messageHash;
                messageIDs[totalCount] = messageID;
                recipients[totalCount] = recipient;
                messageTexts[totalCount] = messageText;
                storedCount++;
                totalCount++;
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
        return sentCount;
    }

    // -----------------------------------------------------------------------
    // Stored Messages Menu
    // -----------------------------------------------------------------------
   //a. Display sender and recipient of all stored messages
    public static String displayStoredMessages(){
        if (storedCount == 0){
            return "No stored messages.";
        }
        StringBuilder result = new StringBuilder();
         for (int i = 0; i < storedCount; i++){
             result.append("Recipient: ").append(recipients[i]).append(" Messages: ")
                     .append(storedMessages[i]).append("\n");
             
               }
         return result.toString();
    }
    
    //b. Display the longest stored message
    public static String longestMessage(){
        if (totalCount ==0){
            return  "No messages available. ";
        }
        String longest = messageTexts[0];
        for (int i = 1; i < totalCount; i++){
            if (messageTexts[i] != null && messageTexts[i].length() > longest.length()){
                longest =messageTexts[i];
            }
        }
           return longest;
    }
   //c. Search for a message by ID and recipient and message 
    public static String searchByMessageID(String searchID){
        for (int i = 0; i < totalCount; i++){
            if (messageIDs[i] != null && messageIDs[i].equals(searchID)){
                return "Recipient: " + recipients[i] + "\nMessage: " + messageTexts[i];
                
            }
        }
        return "Message ID not found. ";
    }
  //d.Search all messages for a particular recipient
    public static String searchByRecipient(String searchRecipient){
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < totalCount; i++){
            if (recipients[i] != null && recipients[i].equals(searchRecipient)){
                
            }
            result.append(messageTexts[i]).append("\n");
        }
         if (result.length() == 0){
      return "No messages found for this recipient.";
    }
      return result.toString();
}
    //e. Delete a message using the message hash
    public static String deleteByHash(String searchHash){
        for(int i = 0; i < totalCount; i++){
            if (messageHashes[i] != null && messageHashes[i].equals(searchHash)){
                String deletedMessage = messageTexts[i];
                //all elements left to fill the gap
               for (int j = i; j < totalCount; i++){
                    messageHashes[i] = messageHashes[i + 1];
                    messageIDs[i] = messageIDs[i + 1];
                    recipients[i] = recipients[i + 1];
                    messageTexts[i] = messageTexts[i + 1];
                }
                messageHashes[totalCount - 1] = null;
                messageIDs[totalCount - 1] = null;
                recipients[totalCount - 1] = null;
                messageTexts[totalCount - 1] =null;
                totalCount--;
                return "Message: \"" + deletedMessage + "\" successfully deleted.";
            }
        }
        return "Message hash not found.";
    }
    //f. Display full report of all stored messages
    public static String displayReport(){
        if (totalCount == 0){
            return "No messages to display.";
        }
        StringBuilder report = new StringBuilder();
        report.append("====MESSAGE REPORT====\n");
      for (int i = 0; i < totalCount; i++){
          if (messageTexts[i] != null){
              report.append("\nMessage Hash: ").append(messageHashes[i]).append("\n");
              report.append("Recipient: ").append(recipients[i]).append("\n");
              report.append("Message: ").append(messageTexts[i]).append("\n");
          }
      }
      return report.toString();
    }
    // Getters used by tests
    public String getMessageHash() {
        return messageHash;
    }

    public String getMessageID() {
        return messageID;
    }
    public static int getSentCount(){
        return sentCount;
    }
    public static String[] getSentMessages(){
        return sentMessages;
    }
}