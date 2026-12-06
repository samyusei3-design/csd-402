/*
Samuel Guizar
12/2/2026
Module 9 Assignment
*/


import java.util.ArrayList;
import java.util.Scanner;

public class GuizarArrayListException {

    public static void main(String[] args) {

        //Create ArrayList containing 10 Strings
        ArrayList<String> items = new ArrayList<>();

        items.add("Apple");
        items.add("Banana");
        items.add("Orange");
        items.add("Grapes");
        items.add("Strawberry");
        items.add("Watermelon");
        items.add("Pineapple");
        items.add("Blueberry");
        items.add("Peach");
        items.add("Mango");

        //Display all items using for-each loop
        System.out.println("List of Items:");

        for (String item : items) {
            System.out.println(item);
        }

        //Create Scanner to receive user input
        try (Scanner input = new Scanner(System.in)) {

            System.out.print("\nEnter the element number you would like to see again (0-9): ");

            try {
                //Autoboxing: int is automatically converted to Integer
                Integer choice = input.nextInt();

                //Auto-unboxing: Integer is converted back to int
                int index = choice;

                //Display selected element
                System.out.println("Selected Element: " + items.get(index));

            } catch (IndexOutOfBoundsException e) {

                //Handle number outside valid range
                System.out.println("Exception: Out of Bounds");

            } catch (java.util.InputMismatchException e) {

                //Handle user entering something other than a number
                System.out.println("Invalid input. Please enter a number between 0 and 9.");
            }
        }
    }
}