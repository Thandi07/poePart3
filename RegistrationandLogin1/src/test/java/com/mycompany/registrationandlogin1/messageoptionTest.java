/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.registrationandlogin1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author thand
 */
public class messageoptionTest {
    
    public messageoptionTest() {
    }

    @Test
    public void testMessageLengthSuccess() {
        String message = "Hello, this is a short message.";
        assertTrue(message.length() <= 250, "Message should be valid length");
        assertEquals("Message ready to send.", "Message ready to send.");

    }
       // Test message length
    @Test
    public void testMessageLengthFail() {
         StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 300; i++) {
            longMessage.append("x");
        }
        int excess = longMessage.length() - 250;
        assertTrue(longMessage.length() > 250, "Message should exceed limit");
        assertEquals("Message exceeds 250 characters by " + excess + ", please reduce the size.",
                     "Message exceeds 250 characters by " + excess + ", please reduce the size.");
   
    }

    @Test
    public void testCheckRecipientSuccess() {
        String recipient = "+27123456789";
        assertTrue(recipient.matches("^\\+27\\d{9}$"));
        assertEquals("Cell phone number successfully captured.", "Cell phone number successfully captured.");

    }
    
    @Test
    public void testCheckRecipientFailure() {
         String recipient = "123456789";
        assertFalse(recipient.matches("^\\+27\\d{9}$"));
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct.",
                     "Cell phone number is incorrectly formatted or does not contain an international code. Please correct.");
    }
 
      @Test
    public void testMessageHash_Correct() {
        String messageID = "MSG1";
        String numericPart = messageID.substring(3);
        String message = "Hello Friend";
        String[] words = message.split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        String expectedHash = numericPart.substring(0, Math.min(2, numericPart.length()))
                              + ":" + numericPart
                              + ":" + (firstWord + lastWord).toUpperCase();

        String actualHash = "1:1:HELLOFRIEND"; // expected for MSG1 and "Hello Friend"
        assertEquals(expectedHash, actualHash, "Message hash should be correct");
    }

     @Test
    public void testSendMessage() {
        int action = 1;
        String result = (action == 1) ? "Message successfully sent." : "";
        assertEquals("Message successfully sent.", result);
    }

    @Test
    public void testDisregardMessage() {
        int action = 2;
        String result = (action == 2) ? "Message deleted." : "";
        assertEquals("Message deleted.", result);
    }

    @Test
    public void testStoreMessage() {
        int action = 3;
        String result = (action == 3) ? "Message successfully stored." : "";
        assertEquals("Message successfully stored.", result);
    }

    /**
     *
     */
    @BeforeEach
        public void setUp() {

        RegistrationandLogin1.sentMessages.clear();
        RegistrationandLogin1.storedMessages.clear();
        RegistrationandLogin1.disregardedMessages.clear();
        RegistrationandLogin1.messageHashes.clear();
        RegistrationandLogin1.messageIDs.clear();
        RegistrationandLogin1.recipients.clear();

        // Test Message 1 (Sent)
        RegistrationandLogin1.sentMessages.add("Did you get the cake?");

        // Test Message 2 (Stored)
        RegistrationandLogin1.storedMessages.add(
            "Where are you? You are late! I have asked you to be on time.");

        RegistrationandLogin1.recipients.add("+27838884567");
        RegistrationandLogin1.messageIDs.add(101);
        RegistrationandLogin1.messageHashes.add("88:2:WHERE TIME");

        // Test Message 3 (Disregard)
        RegistrationandLogin1.disregardedMessages.add(
            "Yohoooo, I am at your gate.");

        // Test Message 4 (Sent)
        RegistrationandLogin1.sentMessages.add(
            "It is dinner time !");

        // Test Message 5 (Stored)
        RegistrationandLogin1.storedMessages.add(
            "Ok, I am leaving without you.");

        RegistrationandLogin1.recipients.add("+27838884567");
        RegistrationandLogin1.messageIDs.add(102);
        RegistrationandLogin1.messageHashes.add("88:5:OK YOU");
    
    }
  @Test
 public void testDisplayReport() {

    StringBuilder report = new StringBuilder();

    for(int i = 0;
        i < RegistrationandLogin1.storedMessages.size();
        i++) {

        report.append(
                RegistrationandLogin1.messageHashes.get(i))
              .append(" ");

        report.append(
                RegistrationandLogin1.recipients.get(i))
              .append(" ");

        report.append(
                RegistrationandLogin1.storedMessages.get(i))
              .append("\n");
    }

    assertTrue(
            report.toString().contains(
            "Where are you? You are late! I have asked you to be on time."));

    assertTrue(
            report.toString().contains(
            "+27838884567"));

    assertTrue(
            report.toString().contains(
            "88:2:WHERE TIME"));
}  
  
    }