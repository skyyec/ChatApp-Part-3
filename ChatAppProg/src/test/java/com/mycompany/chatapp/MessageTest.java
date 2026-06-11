package com.mycompany.chatapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {
 
    //-----------
    // PART 2 TEST 1 
    // Check if Message ID has 10 numbers
    // ----------

    @Test 

    public void testCheckMessageID() { 

 

        MessageClass msg = new MessageClass( 
                "1234567890", 
                "+27838884567", 
                "Hello", 
                1); 
 
        assertTrue(msg.checkMessageID()); 

    } 

    // Check Recipient Number

    @Test 

    public void testCheckRecipientCell() { 
        MessageClass msg = new MessageClass( 
                "1234567890", 
                "+27838884567", 
                "Hello", 
                1); 
 
        assertTrue(msg.checkRecipientCell()); 

    } 
  
    
    // Check Message Length 
    @Test 

    public void testCheckMessageLength() { 
 
        MessageClass msg = new MessageClass( 
                "1234567890", 
                "+27838884567", 
                "Hello", 
                1); 

        assertTrue(msg.checkMessageLength()); 

    } 


    // Check Message Hash 
    @Test 

    public void testCreateMessageHash() { 

        MessageClass msg = new MessageClass( 
                "1234567890", 
                "+27838884567", 
                "Hi Thanks", 
                0); 


        assertEquals( 
                "12:0:HITHANKS", 
                msg.createMessageHash()); 

    } 

 
    // Verifying the total number of messages 

    @Test 

    public void testReturnTotalMessages() { 

        int before = MessageClass.totalMessages; 
        MessageClass msg = new MessageClass( 
                "1234567890", 
                "+27838884567", 
                "Hello", 
                1); 

        assertEquals( 
                before + 1, 
                msg.returnTotalMessages()); 

    } 


    // --------------------
    // PART 3 TEST 1 
    // Test Stored Messages Array 
    // --------------------

    @Test 

    public void testStoredMessagesArray() { 

        MessageClass.storedCount = 0;
 
        MessageClass m1 = new MessageClass( 
                "0833456789", 
                "+27834557896", 
                "Did you get the cake?", 

                0); 

        MessageClass m2 = new MessageClass( 
                "0838884567", 
                "+27838884567", 
                "It is dinner time!", 

                1); 

        m1.storedMessages(); 
        m2.storedMessages(); 

        assertEquals( 
                "Did you get the cake?", 
                MessageClass.storedMessages[0]); 


        assertEquals( 
                "It is dinner time!", 
                MessageClass.storedMessages[1]); 

    } 
    // Part3 Test 2 
    // Longest stored message 

    @Test 
    public void testLongestMessage() { 
        MessageClass.storedCount = 0; 
        MessageClass m1 = new MessageClass( 
                "0833456789", 
                "+27834557896", 
                "Did you get the cake?", 
                0); 

        MessageClass m2 = new MessageClass( 
                "0838884567", 
                "+27838884567", 
                "Where are you? You are late! I have asked you to be on time.", 
                1); 

        m1.storedMessages(); 
        m2.storedMessages(); 


        assertEquals( 
                "Where are you? You are late! I have asked you to be on time.", 
                MessageClass.longestMessage()); 

    } 

    // Part 3 Test 3 
    // Searching message by messageID

    @Test 
    public void testSearchMessageID() { 

        MessageClass.storedCount = 0; 
        MessageClass m1 = new MessageClass( 
                "0838884567", 
                "+27838884567", 
                "It is dinner time!", 
                0); 
 
        m1.storedMessages(); 

        boolean found = false;

        for (int i = 0; i < MessageClass.storedCount; i++) { 
            if (MessageClass.messageIDs[i] 
                    .equals("0838884567")) { 
                assertEquals( 
                        "It is dinner time!", 
                        MessageClass.storedMessages[i]); 

                found = true; 

            } 

        } 

        assertTrue(found); 
    } 

    // Part 3 Test 4
    // Deleting a message using hash
    @Test 
    public void testDeleteMessageByHash() { 
 
        MessageClass.storedCount = 0; 
        MessageClass m1 = new MessageClass( 
                "0838884567", 
                "+27838884567", 
                "Where are you?", 
                0); 

        m1.storedMessages(); 
        String hash = 
                MessageClass.messageHashes[0]; 
 
        MessageClass.deleteMessage(hash); 
        assertEquals( 

                "", 

                MessageClass.storedMessages[0]); 

    } 

 
    // Part 3 Test 5 
    // Verify store message method 

    @Test 

    public void testStoreMessage() { 
        MessageClass.storedCount = 0; 
        MessageClass msg = new MessageClass( 
                "1234567890", 
                "+27838884567", 
                "Stored Message Test", 
                1); 

        msg.storedMessages(); 
        assertEquals( 
                "Stored Message Test", 
                MessageClass.storedMessages[0]); 

    } 


    // Part 3 Test 6 
    //checking if recipient is stored correctly 

 
    @Test
    public void testRecipientStored() { 

        MessageClass.storedCount = 0; 
        MessageClass msg = new MessageClass( 
                "1234567890", 
                "+27838884567", 
                "Hello", 
                1); 

        msg.storedMessages(); 
       
        assertEquals( 
                "+27838884567", 
                MessageClass.recipients[0]); 

    } 


    // Part 3 Test 7 
    // Check if Hash is stored correctly

    @Test 
    public void testHashStored() { 
        MessageClass.storedCount = 0; 
        MessageClass msg = new MessageClass( 
                "1234567890", 
                "+27838884567", 
                "Hi Thanks", 
                0);

        msg.storedMessages(); 
        assertEquals( 
                "12:0:HITHANKS", 
                MessageClass.messageHashes[0]); 

    } 

} 

 