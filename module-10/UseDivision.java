/*
Samuel Guizar
12/12/26
Module 10 Assignment
*/

public class UseDivision {
    public static void main(String[] args) {

        //Create two international divisions
        InternationalDivision international1 =
                new InternationalDivision("European Division", 101,
                        "Italy", "Italian");

        InternationalDivision international2 =
                new InternationalDivision("Asian Division", 102,
                        "China", "Chinese");

        //Create two domestic divisions
        DomesticDivision domestic1 =
                new DomesticDivision("Eastern Division", 001,
                        "North Carolina");

        DomesticDivision domestic2 =
                new DomesticDivision("Western Division", 002,
                        "New Mexico");

        //Display division information
        international1.display();
        international2.display();

        domestic1.display();
        domestic2.display();
    }
}