/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package quickchat;

import java.util.Random;
import java.util.Scanner;

public class QuickChat {

    static Scanner input = new Scanner(System.in);

    // Login details
    static String savedUsername = "student";
    static String savedPassword = "12345";

    // Message counter
    static int totalMessagesSent = 0;

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("        WELCOME TO QUICKCHAT        ");
        System.out.println("====================================");

        // Login Section
        boolean loginSuccess = loginUser();

        if (loginSuccess) {

            System.out.println("\nWelcome to QuickChat.");

            // Ask user how many messages they want to send
            System.out.print("Enter the number of messages you would like to send: ");
            int numberOfMessages = input.nextInt();
            input.nextLine();

            int sentCount = 0;

            while (true) {

                System.out.println("\n========= QUICKCHAT MENU =========");
                System.out.println("1. Send Messages");
                System.out.println("2. Show recently sent messages");
                System.out.println("3. Quit");
                System.out.print("Choose an option: ");

                int option = input.nextInt();
                input.nextLine();

                switch (option) {

                    case 1:

                        if (sentCount < numberOfMessages) {

                            sendMessage();
                            sentCount++;

                        } else {

                            System.out.println("\nYou have already sent all your messages.");
                        }

                        break;

                    case 2:

                        System.out.println("\nComing Soon.");
                        break;

                    case 3:

                        System.out.println("\nThank you for using QuickChat.");
                        System.out.println("Total messages sent: " + totalMessagesSent);
                        System.exit(0);
                        break;

                    default:

                        System.out.println("\nInvalid option. Please choose again.");
                }
            }

        } else {

            System.out.println("\nLogin failed. Program closing.");
        }
    }

    // Login Method
    public static boolean loginUser() {

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        if (username.equals(savedUsername) && password.equals(savedPassword)) {

            System.out.println("\nLogin successful!");
            return true;

        } else {

            System.out.println("\nIncorrect username or password.");
            return false;
        }
    }

    // Send Message Method
    public static void sendMessage() {

        Random random = new Random();

        // Generate random 10-digit message ID
        long messageID = 1000000000L + (long) (random.nextDouble() * 9000000000L);

        // Recipient number
        System.out.print("Enter recipient cellphone number: ");
        String recipient = input.nextLine();

        // Validate cellphone number
        if (!recipient.matches("\\d{10}")) {

            System.out.println("Cellphone number must contain exactly 10 digits.");
            return;
        }

        // Message text
        System.out.print("Enter your message: ");
        String message = input.nextLine();

        // Validate message length
        if (message.length() > 250) {

            System.out.println("Please enter a message of less than 250 characters.");
            return;

        } else {

            System.out.println("Message captured successfully.");
        }

        // Generate Message Hash
        String[] words = message.split(" ");

        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        String messageHash = String.valueOf(messageID).substring(0, 2)
                + ":"
                + totalMessagesSent
                + ":"
                + firstWord
                + ":"
                + lastWord;

        // Display message details
        System.out.println("\n========== MESSAGE DETAILS ==========");
        System.out.println("Message ID: " + messageID);
        System.out.println("Message Hash: " + messageHash);
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);

        // Send options
        System.out.println("\nChoose what to do with the message:");
        System.out.println("1. Send Message");
        System.out.println("2. Disregard Message");
        System.out.println("3. Store Message to send later");
        System.out.print("Select option: ");

        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {

            case 1:
                totalMessagesSent++;
                System.out.println("\nMessage successfully sent.");
                break;

            case 2:
                System.out.println("\nMessage disregarded.");
                break;

            case 3:
                System.out.println("\nMessage successfully stored.");
                break;

            default:
                System.out.println("\nInvalid option selected.");
        }
    }
}

