package com.mycompany.chatapp;

public class MessageClass {

    static Object longestMessage() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static void deleteMessage(String hash) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    private final String messageID; 
    private final String recipient; 
    private final String message; 
    private final int messageNumber; 

    static int totalMessages = 0; 

 
    // PART 3 ARRAYS 
    static String[] storedMessages = new String[80]; 
    static String[] recipients = new String[80]; 
    static String[] messageHashes = new String[80]; 
    static String[] messageIDs = new String[80]; 
    static int storedCount = 0; 


    // Constructor 
    public MessageClass(String messageID, 
                        String recipient, 
                        String message, 
                        int messageNumber) { 

 

        this.messageID = messageID; 
        this.recipient = recipient; 
        this.message = message; 
        this.messageNumber = messageNumber; 
        totalMessages++; 

    } 

    // Check Message ID 
    public boolean checkMessageID() { 
        return messageID.length() == 10; 

    } 

    // Check Recipient Cell 
    public boolean checkRecipientCell() { 
        return recipient.startsWith("+27") 
                && recipient.length() <= 12; 

    } 

    // Check Message Length 
    public boolean checkMessageLength() { 
        return message.length() <= 250; 
    }

    Object createMessageHash() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    int returnTotalMessages() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void storedMessages() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    } 
}