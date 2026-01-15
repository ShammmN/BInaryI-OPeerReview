/*
 * Name: Binary I/O Peer Review Exercise
 * Purpose: Write a program to decode an encrypted file. Your program should prompt the user to enter an input file name for the encrypted 
 * file and an output file name for the unencrypted version of the input file. 
 * Programmer: Sham Nemer
 * Date: 01 / 14 / 2026
 */

// Importing the Scammer class to read user input
import java.util.Scanner;

// Creating the binaryDecode class
public class binaryDecode {
    // Creating the main method
    public static void main(String[] args) {
        // Using the scanner class to create a varaible for user input
        Scanner input = new java.util.Scanner(System.in);
        
        // Asking the user to enter the input and output file names
        System.out.print("Please enter the input file name for the encrypted file: ");
        String inputFileName = input.nextLine();
        System.out.print("Please enter the output file name for the unencrypted file: ");
        String outputFileName = input.nextLine();
        
        // Using try and catch to handle file I/O exceptions
        try (
            // Creating the file input and output streams
            java.io.FileInputStream inputFile = new java.io.FileInputStream(inputFileName);
            java.io.FileOutputStream outputFile = new java.io.FileOutputStream(outputFileName);
        ) 
        {
            // Creating a variable to hold the file data/bytes being read
            int fileData;
            // Reading each byte from the input file and decrypting it to write it to the output file
            while ((fileData = inputFile.read()) != -1) {
                outputFile.write(fileData - 5); 
            }

            // Outputting message to confirm the file is decrypted and saved as the specified output file name
            System.out.println("The encrypted file has been decrypted and is in a new file saved as: " + outputFileName);

        // Catching any file not found and I/O exceptions
        } catch (java.io.FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (java.io.IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
        input.close();
    }     
}
