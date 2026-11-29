/*
Samuel Guizar
11/28/26
Module 8 Assignment
*/

import java.util.ArrayList;
import java.util.Scanner;

public class GuizarArrayListTest {

    //Method to find largest number in ArrayList
    public static Integer max(ArrayList<Integer> list) {

        //Return 0 if list is empty
        if (list.isEmpty()) {
            return 0;
        }

        //Start with first number in list
        Integer largest = list.get(0);

        //Check each number in ArrayList
        for (Integer number : list) {
            if (number > largest) {
                largest = number;
            }
        }

        return largest;
    }

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            //Create ArrayList to store user input
            ArrayList<Integer> numbers = new ArrayList<>();

            System.out.println("Enter integers (enter 0 to stop):");

            int number = -1;

            //Continue accepting numbers until 0 is entered
            while (number != 0) {
                System.out.print("Enter a number: ");

                try {
                    number = input.nextInt();
                    numbers.add(number);
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Invalid input. Please enter an integer.");
                    input.next();
                }
            }

            //Send ArrayList to max method
            Integer largest = max(numbers);

            //Display largest number
            System.out.println("\nThe largest number entered is: " + largest);
        }
    }
}