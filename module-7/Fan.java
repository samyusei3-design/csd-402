/*
Samuel Guizar
11/20/26
Module 6 Assignment
*/


public class Fan {

    //Constants for fan speed
    public static final int STOPPED = 0;
    public static final int SLOW = 1;
    public static final int MEDIUM = 2;
    public static final int FAST = 3;

    //Private fields
    private int speed;
    private boolean on;
    private double radius;
    private String color;

    //No argument constructor
    public Fan() {
        this.speed = STOPPED;
        this.on = false;
        this.radius = 6;
        this.color = "white";
    }

    //Constructor with arguments
    public Fan(int speed, boolean on, double radius, String color) {
        this.speed = speed;
        this.on = on;
        this.radius = radius;
        this.color = color;
    }

    //Get and set for speed
    public int getSpeed() {
        return this.speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    //Get and set for on
    public boolean isOn() {
        return this.on;
    }

    public void setOn(boolean on) {
        this.on = on;
    }

    //Get and set for radius
    public double getRadius() {
        return this.radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    //Get and set for color
    public String getColor() {
        return this.color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    //Return a description of the fan
    @Override
    public String toString() {

        if (this.on) {
            return "Fan Speed: " + this.speed
                    + "\nFan Radius: " + this.radius
                    + "\nFan Color: " + this.color
                    + "\nFan is On";
        } else {
            return "Fan Radius: " + this.radius
                    + "\nFan Color: " + this.color
                    + "\nFan is Off";
        }
    }
}