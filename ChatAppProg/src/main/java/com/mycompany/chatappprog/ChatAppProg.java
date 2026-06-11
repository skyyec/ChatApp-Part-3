package com.mycompany.chatappprog;

import java.util.Scanner;

public class ChatAppProg {

//Part 3 Arrays 
static String[] storedMessages = new String[80];
static String[] messageHashes = new String[80];
static int[] messageIDs = new int[80];
static String[] senders = new String[80];
static String[] recipients = new String[80];
static int storedCount = 0;

public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    // ---- Registration ----
    System.out.println("\n---- Registration ----");

    System.out.print("Enter your Name: ");
    String name = input.nextLine();

    System.out.print("Enter your Surname: ");
    String surname = input.nextLine();

    String username;
    while (true) {
        System.out.print("Enter your Username: ");
        username = input.nextLine();
        if (checkUsername(username)) {
            System.out.println("Username successfully captured");
            break;
        } else {
            System.out.println("Username is not correctly formatted, must be at least 5 characters long and include an underscore, try again.");
        }
    }

    String password;
    while (true) {
        System.out.print("Enter your Password: ");
        password = input.nextLine();
        if (checkPasswordComplexity(password)) {
            System.out.println("Password successfully captured");
            break;
        } else {
            System.out.println("Password is not correctly formatted, it should be at least 8 characters long, try again.");
        }
    }

    String phone;
    while (true) {
        System.out.print("Enter Phone Number (digits after +27): ");
        String digits = input.nextLine();
        phone = "+27" + digits;
        if (checkCellPhoneNumber(phone)) {
            System.out.println("Cell phone number successfully added");
            break;
        } else {
            System.out.println("Cell phone number is not correctly formatted, try again.");
        }
    }

    // ---- Login ----
    System.out.println("\n---- Login Now ----");
    while (true) {
        System.out.print("Enter Username: ");
        String userCredentials = input.nextLine();

        System.out.print("Enter Password: ");
        String accessPass = input.nextLine();

        if (userCredentials.equals(username) && accessPass.equals(password)) {
            System.out.println("Welcome " + name + " " + surname + ", it is great to see you again!");
            break;
        } else {
            System.out.println("Username or password incorrect, try again.");
        }
    }

    // ---- Part 2: QuickChat ----
    System.out.println("\nWelcome to QuickChat");

    System.out.print("How many messages would you like to enter: ");
    int numberOfMessages = Integer.parseInt(input.nextLine());

    for (int i = 1; i <= numberOfMessages; i++) {

        System.out.println("\n--- Message " + i + " of " + numberOfMessages + " ---");
        System.out.println("1) Send a Message");
        System.out.println("2) Show recent Messages (Coming Soon)");
        System.out.println("3) Quit");
        System.out.println("4) Stored Messages"); //Part 3 
        System.out.print("Your choice: ");
        String choice = input.nextLine();

        if (choice.equals("1")) {

            System.out.print("Enter recipient phone number (digits after +27): ");
            String recipientPhone = "+27" + input.nextLine();
            if (recipientPhone.length() <= 13) {
                System.out.println("Phone number successfully captured");
            } else {
                System.out.println("Invalid phone number, should not be more than 13 characters long.");
            }

            System.out.print("Type your message (max 250 characters): ");
            String message = input.nextLine();
            if (message.length() > 250) {
                System.out.println("Message is too long! Keep it under 250 characters.");
                continue;
            }

            // JSON Output
            String jsonMessage = "{"
                    + "\"Username\":\"" + username + "\","
                    + "\"phone\":\"" + recipientPhone + "\","
                    + "\"message\":\"" + message + "\""
                    + "}";
            System.out.println("\nJSON Output:");
            System.out.println(jsonMessage);

            // Message Hash
            String[] words = message.split(" ");
            String firstWord = words[0];
            String lastWord = words[words.length - 1];
            String hash = (recipientPhone.substring(0, 3) + ":" + i + ":" + firstWord + lastWord).toUpperCase();
            System.out.println("\nMessage Hash: " + hash);

            // Action Menu
            System.out.println("\nWhat do you want to do?");
            System.out.println("1) Send      - Send the message");
            System.out.println("2) Disregard - Delete the message");
            System.out.println("3) Store     - Save the message");
            System.out.print("Your action: ");
            String action = input.nextLine().toLowerCase();

            if (action.equals("send") || action.equals("1")) {
                System.out.println("Message successfully sent!");
                System.out.println("To: " + recipientPhone);
                System.out.println("Message: " + message);
                System.out.println("Hash: " + hash);
            } else if (action.equals("disregard") || action.equals("2")) {
                System.out.println("Message deleted.");
            } else if (action.equals("store") || action.equals("3")) {
                System.out.println("Message successfully stored.");
            } else {
                System.out.println("Unknown action. Message disregarded.");
            }

        } else if (choice.equals("2")) {
            System.out.println("Coming Soon!");
        } else if (choice.equals("3")) {
            System.out.println("Goodbye!");
            break;
        } else if (choice.equals("4")) {
            
            System.out.println("\n ----Stored Message Menu ----"); //PART 3 
            //PART 3 
            System.out.println("1. Display sender and recipient of all stored messages");
            System.out.println("2. Display longest stored message");
            System.out.println("3. Search by MessageID and display the corresponding recipient and message");
            System.out.println("4. Search for all the messages stored by a particular recipient");
            System.out.println("5. Delete a message using the message Hash");
            System.out.println("6. Display full report lists the full details of all the stored messages");
            System.out.print("Choose option: ");
            String option = input.nextLine();
            
            switch(option){
                
                case "1" -> {
                    for (int x =0; x <storedCount; x++){
                        System.out.println("Sender: " + senders[x]);
                        System.out.println("Recipient:" + recipients[x]);
                        System.out.println();
                    }
                }
                    
                case "2" -> {
                    String longest = "";
                    for(int x = 0; x <storedCount; x++){
                        if(storedMessages[x].length() > longest.length()){
                            longest = storedMessages[x];
                        }
                    }
                    System.out.println("Longest Message:");
                    System.out.println(longest);
                }
                    
                case "3" -> {
                    System.out.print("Enter Message ID:");
                    int searchID = Integer.parseInt(input.nextLine());
                    
                    boolean foundID = false;
                    
                    for(int x = 0; x < storedCount; x++){
                        if(messageIDs[x] ==searchID){
                            System.out.println("Recipient:" + recipients[x]);
                            
                            foundID = true;
                        }
                    }
                    
                    if(!foundID){
                        System.out.println("MessageID is not found ");
                    }
                }
                    
                case "4" -> {
                    System.out.print("Enter recipients number :");
                    String searchRecipient = input.nextLine();
                    
                    boolean foundRecipient = false;
                    
                    for(int x = 0; x < storedCount; x++ ){
                        if(recipients[x].equals(searchRecipient)){
                            System.out.println(storedMessages[x]);
                            
                            foundRecipient = true;
                        }
                    }
                    
                    if(!foundRecipient){
                        System.out.println("No messages found.");
                    }
                }
                    
                case "5" -> {
                    System.out.print("Enter Message Hash:");
                    String hashSearch = input.nextLine().toUpperCase();
                    
                    boolean foundHash = false;
                    
                    for(int x = 0; x < storedCount; x++){
                        if(messageHashes[x].equals(hashSearch)){
                            storedMessages[x] = "Deleted";
                            
                            System.out.println("Message Deleted.");
                            
                            foundHash = true;
                        }
                    }
                    
                    if(!foundHash){
                        System.out.println("Hash is not found.");
                    }
                }
                    
                case "6" -> {
                    System.out.println("---Full Report---");
                    for(int x = 0; x < storedCount; x++){
                        System.out.println("MessageID : " + messageIDs[x]);
                        System.out.println("Sender : " + senders[x]);
                        System.out.println("Recipient : " + recipients[x]);
                        System.out.println("Hash : " + messageHashes[x]);
                        System.out.println("Message : " + storedMessages[x]);
                        System.out.println("---------------------");
                    }
                }
                    
                default -> {
                }
            }
            System.out.println("Invalid choice. Try again.");
            i--;
        }
    }

    System.out.println("\nAll done! Thanks for using QuickChat.");
    input.close();
}

public static boolean checkUsername(String username) {
    return username.contains("_") && username.length() >= 5;
}

public static boolean checkPasswordComplexity(String password) {
    return password.length() >= 8;
}

public static boolean checkCellPhoneNumber(String numberPhone) {
    return numberPhone.startsWith("+27") && numberPhone.length() <= 13;
}
}
