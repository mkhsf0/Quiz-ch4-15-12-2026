/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/QuizAOOP.java to edit this template
 */
package aoopquiz;

import java.io.*;
import java.util.Scanner;

/**
 *
 * @author moh
 */
public class QuizAOOP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            // 1. Read text from keyboard
            Scanner in = new Scanner(System.in);
            System.out.print("Enter text: ");
            String text = in.nextLine();

            // 2. Write text to file
            FileWriter writer = new FileWriter("data.txt");
            writer.write(text);
            writer.close();

            // 3. Read text back from file
            Scanner reader = new Scanner(new File("data.txt"));
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();
            in.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
