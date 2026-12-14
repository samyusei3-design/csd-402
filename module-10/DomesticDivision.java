/*
Samuel Guizar
12/12/26
Module 10 Assignment
*/

public class DomesticDivision extends Division {
    private String state;

    //Constructor
    public DomesticDivision(String divisionName, int accountNumber,
                            String state) {
        super(divisionName, accountNumber);
        this.state = state;
    }

    //Display division information
    @Override
    public void display() {
        System.out.println("Domestic Division");
        System.out.println("Division Name: " + divisionName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("State: " + state);
        System.out.println();
    }
}