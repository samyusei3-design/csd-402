/*
Samuel Guizar
11/20/26
Module 6 Assignment
*/


import java.util.ArrayList;

public class UseFans {

    //Method to display collection of fans
    public static void displayFans(ArrayList<Fan> fans) {

        for (int i = 0; i < fans.size(); i++) {

            System.out.println("Fan " + (i + 1) + ":");

            displayFan(fans.get(i));

            System.out.println();
        }
    }

    //Method to display single fan
    public static void displayFan(Fan fan) {

        //Display fan speed
        System.out.print("Fan Speed: ");

        switch (fan.getSpeed()) {
            case Fan.STOPPED -> System.out.println("Stopped");
            case Fan.SLOW -> System.out.println("Slow");
            case Fan.MEDIUM -> System.out.println("Medium");
            case Fan.FAST -> System.out.println("Fast");
            default -> System.out.println("Unknown Speed");
        }

        //Display fan information
        System.out.println("Fan Radius: " + fan.getRadius());
        System.out.println("Fan Color: " + fan.getColor());

        if (fan.isOn()) {
            System.out.println("Fan is On");
        } else {
            System.out.println("Fan is Off");
        }
    }

    //Main method to test Fan class
    public static void main(String[] args) {

        //Create collection of fans
        ArrayList<Fan> fans = new ArrayList<>();

        //Create fan instances
        Fan fan1 = new Fan();
        Fan fan2 = new Fan(Fan.FAST, true, 10, "blue");
        Fan fan3 = new Fan(Fan.MEDIUM, true, 8, "black");

        //Add fans to collection
        fans.add(fan1);
        fans.add(fan2);
        fans.add(fan3);

        //Display all fans in collection
        System.out.println("Displaying All Fans:");
        System.out.println();

        displayFans(fans);

        //Display individual fan
        System.out.println("Displaying Individual Fan:");
        System.out.println();

        displayFan(fan2);
    }
}