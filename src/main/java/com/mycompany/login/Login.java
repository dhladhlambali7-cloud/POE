package com.mycompany.login;
import java.util.Scanner;

/**
 * Login class - handles registration, login, and runs QuickChat
 * Run THIS file to start the whole program
 */
public class Login {

    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;

    // -----------------------------------------------------------------------
    // CONSTRUCTOR
    // -----------------------------------------------------------------------
    public Login(String username, String password, String cellPhoneNumber,
                 String firstName, String lastName) {
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // -----------------------------------------------------------------------
    // METHOD 1: checkUserName()
    // Must contain "_" and be 5 or fewer characters
    // -----------------------------------------------------------------------
    public boolean checkUserName() {
        boolean hasUnderscore = username.contains("_");
        boolean correctLength = username.length() <= 5;
        return hasUnderscore && correctLength;
    }

    // -----------------------------------------------------------------------
    // METHOD 2: checkPasswordComplexity()
    // Must be 8+ chars, have capital, number, and special character
    // -----------------------------------------------------------------------
    public boolean checkPasswordComplexity() {
        if (password.length() < 8) {
            return false;
        }
        boolean hasCapital = false;
        boolean hasNumber  = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                hasCapital = true;
            } else if (Character.isDigit(c)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }
        return hasCapital && hasNumber && hasSpecial;
    }

    // -----------------------------------------------------------------------
    // METHOD 3: checkCellPhoneNumber()
    // Must start with "+" country code
    // ATTRIBUTION: Regex adapted from https://www.baeldung.com/java-regex-phone-number
    // -----------------------------------------------------------------------
    public boolean checkCellPhoneNumber() {
        String regex = "\\+[0-9]{1,3}[0-9]{6,10}";
        return cellPhoneNumber.matches(regex);
    }

    // -----------------------------------------------------------------------
    // METHOD 4: registerUser()
    // -----------------------------------------------------------------------
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your username " +
                   "contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password " +
                   "contains at least eight characters, a capital letter, a number, " +
                   "and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        return "Username successfully captured.\n" +
               "Password successfully captured.\n" +
               "Cell phone number successfully added.";
    }

    // -----------------------------------------------------------------------
    // METHOD 5: loginUser()
    // -----------------------------------------------------------------------
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return username.equals(enteredUsername) && password.equals(enteredPassword);
    }

    // -----------------------------------------------------------------------
    // METHOD 6: returnLoginStatus()
    // -----------------------------------------------------------------------
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // -----------------------------------------------------------------------
    // MAIN METHOD — start here
    // -----------------------------------------------------------------------
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("        WELCOME TO QUICKCHAT            ");
        System.out.println("========================================");

        // ===================================================================
        // REGISTRATION
        // ===================================================================
        System.out.println("\n--- REGISTRATION ---");

        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter a username (must contain _ and be max 5 characters): ");
        String username = scanner.nextLine();

        System.out.print("Enter a password (min 8 chars, capital, number, special char): ");
        String password = scanner.nextLine();

        System.out.print("Enter your cell number (include international code e.g. +27): ");
        String cellPhone = scanner.nextLine();

        Login user = new Login(username, password, cellPhone, firstName, lastName);

        String registrationResult = user.registerUser();
        System.out.println("\n" + registrationResult);

        if (!registrationResult.startsWith("Username successfully")) {
            System.out.println("Registration failed. Please restart and try again.");
            scanner.close();
            return;
        }

        // ===================================================================
        // LOGIN
        // ===================================================================
        System.out.println("\n--- LOGIN ---");

        System.out.print("Enter your username: ");
        String loginUsername = scanner.nextLine();

        System.out.print("Enter your password: ");
        String loginPassword = scanner.nextLine();

        System.out.println("\n" + user.returnLoginStatus(loginUsername, loginPassword));

        if (!user.loginUser(loginUsername, loginPassword)) {
            System.out.println("Login failed. Please restart and try again.");
            scanner.close();
            return;
        }

        // ===================================================================
        // HOW MANY MESSAGES
        // ===================================================================
        System.out.print("\nHow many messages would you like to send? ");
        int numMessages = Integer.parseInt(scanner.nextLine());

        // ===================================================================
        // QUICKCHAT MAIN MENU — switch handles each option
        // ===================================================================
        System.out.println("\nWelcome to QuickChat.");

        boolean running = true;

        while (running) {

            System.out.println("\n--- MENU ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.println("4) Stored Messages");
            System.out.print("Choose an option: ");

            int menuChoice = Integer.parseInt(scanner.nextLine());

            switch (menuChoice) {

                case 1:
                    // Send messages loop
                    for (int i = 1; i <= numMessages; i++) {

                        System.out.println("\n--- Message " + i + " of " + numMessages + " ---");

                        System.out.print("Enter recipient cell number (e.g. +27...): ");
                        String recipient = scanner.nextLine();

                        System.out.print("Enter your message (max 250 characters): ");
                        String messageText = scanner.nextLine();

                        // Check message length
                        if (messageText.length() > 250) {
                            int over = messageText.length() - 250;
                            System.out.println("Message exceeds 250 characters by " + over +
                                               "; please reduce the size.");
                            i--; // Let them try again
                            continue;
                        }

                        // Create the message object
                        Message msg = new Message(i, recipient, messageText);

                        // Show details
                        System.out.println(msg.checkRecipientCell());
                        System.out.println("Message ID generated: " + msg.getMessageID());
                        System.out.println("Message Hash: " + msg.getMessageHash());

                        // Ask what to do with the message
                        System.out.println("\nWhat would you like to do?");
                        System.out.println("1) Send Message");
                        System.out.println("2) Disregard Message");
                        System.out.println("3) Store Message to send later");
                        System.out.print("Choose: ");

                        int sendChoice = Integer.parseInt(scanner.nextLine());
                        System.out.println(msg.sentMessage(sendChoice));

                        // If disregarded, redo this message slot
                        if (sendChoice == 2) {
                            i--;
                        }
                    }

                    System.out.println("\nTotal messages sent: " + Message.returnTotalMessages());
                    break;

                case 2:
                    System.out.println("Coming Soon.");
                    break;

                case 3:
                    System.out.println("\nThank you for using QuickChat. Goodbye!");
                    System.out.println("\nTotal messages sent: " + Message.returnTotalMessages());
                    running = false;
                    break;
                
                case 4:
                    boolean storedMenuRunning = true;
                    
                    while (storedMenuRunning){
                       System.out.println("\n--STORED MESSAGES MENU--");
                       System.out.println("a) Display sender and recipient of all stored messages");
                       System.out.println("b) Display the longest message");
                       System.out.println("c) Search for a message by ID");
                       System.out.println("d) Search messages by recipient");
                       System.out.println("e) Delete a message using message hash");
                       System.out.println("f) Display full report ");
                       System.out.println("g) Back to main menu");
                       System.out.print("choose: ");
                       
                   String subChoice = scanner.nextLine();
                   
              switch (subChoice){
                  
                  case "a":
                       System.out.println(Message.displayStoredMessages());
                         
                       break;
                  
                  case "b":
                       System.out.println("Longest message: " + Message.longestMessage());
                      
                       break;
                  case "c":
                       System.out.print("Enter message ID to search: ");
                       String searchID = scanner.nextLine();
                       System.out.println(Message.searchByMessageID(searchID));
                        
                       break;
                       
                  case "d":
                      System.out.print("Enter recipient number to search: ");
                      String searchRecipient = scanner.nextLine();
                      System.out.println(Message.searchByRecipient(searchRecipient));
                       
                      break;
                      
                  case "e":
                      System.out.print("Enter message hash to delete: ");
                      String searchHash = scanner.nextLine();
                      System.out.println(Message.deleteByHash(searchHash));
                      
                       break;
                       
                   case "f":
                       System.out.println(Message.displayReport());
                       
                        break;
                        
                   case "g":
                        storedMenuRunning = false;
                         
                        break;
                      
                   default:
                       System.out.println("Invalid option.");
                       
                        break;
                   
                   }
                 
                }
                            
                default:
                    System.out.println("Invalid option. Please choose 1, 2, 3 or 4 .");
                    break;
            }
        }

        scanner.close();

        System.out.println("\n========================================");
        System.out.println("           PROGRAM COMPLETE             ");
        System.out.println("========================================");
    }
}

   

