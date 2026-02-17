import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        String partyChoice;

        System.out.print("Enter your party affiliation (D = Democrat, R = Republican, I = Independent): ");
        partyChoice = in.nextLine().toUpperCase(); // convert to uppercase to handle lowercase input

        if (partyChoice.equals("D")) {
            System.out.println("You get a Democratic Donkey.");
        } else if (partyChoice.equals("R")) {
            System.out.println("You get a Republican Elephant.");
        } else if (partyChoice.equals("I")) {
            System.out.println("You get an Independent Man.");
        } else {
            System.out.println("Error: Must choose R, D, or I.");
        }

    }
}

