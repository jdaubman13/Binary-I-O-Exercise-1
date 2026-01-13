import java.io.*;

/**
 * Exercise 1: Write 100 random integers to a text file
 * 
 * Requirements:
 * - Create a file named Exercise17_01.txt if it does not exist
 * - If the file already exists, APPEND new data (don't overwrite)
 * - Write 100 integers created randomly (use Math.random())
 * - Integers should be separated by a space
 * - Use text I/O (PrintWriter)
 * 
 * @author Jack Daubman
 */
public class Exercise17_01 {

    public static void main(String[] args) throws IOException {

        // Create a File object
        File file = new File("Exercise17_01.txt");

        try (PrintWriter output = new PrintWriter(new FileWriter(file, true))) {

            //100 random numbers
            for (int i = 0; i < 100; i++) {
                int randomNum = (int)(Math.random() * 100); // 0–99
                output.print(randomNum + " ");
            }
        }

        System.out.println("100 random integers written to Exercise17_01.txt");
    }
}
