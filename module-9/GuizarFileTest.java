/*
Samuel Guizar
12/2/2026
Module 9 Assignment
*/

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class GuizarFileTest {

    public static void main(String[] args) {

        //Create file
        File file = new File("data.file");

        //Create Random object
        Random random = new Random();

        try {
            //Create file if it doesnt exist
            if (file.createNewFile()) {
                System.out.println("New file created: data.file");
            } else {
                System.out.println("File already exists. Adding numbers.");
            }

            //Open file in append mode
            FileWriter writer = new FileWriter(file, true);

            //Write 10 randomly generated numbers
            for (int i = 0; i < 10; i++) {

                int number = random.nextInt(100);

                writer.write(number + " ");
            }

            //Close file after writing
            writer.close();

            System.out.println("10 random numbers written to the file.");

            //Reopen file and read contents
            Scanner reader = new Scanner(file);

            System.out.println("\nContents of data.file:");

            while (reader.hasNext()) {
                System.out.print(reader.next() + " ");
            }

            //Close file after reading
            reader.close();

        } catch (IOException e) {

            System.out.println("An error occurred while working with the file.");
            e.printStackTrace();
        }
    }
}