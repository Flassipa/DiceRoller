import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        // Dice Roller

        // declaring variables

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int numOfDice;
        int total = 0;

        // get the number of dice from the user

        System.out.print("Enter the number of dice to roll: ");
        numOfDice = scanner.nextInt();
        System.out.println();

        // check if number of dice is greater than 0
        // roll the dice
        // get the total

        if(numOfDice > 0){

            for(int i = 0; i < numOfDice; i++) {
                int roll = random.nextInt(1, 7);
                printDie(roll);
                System.out.println("You rolled: " + roll);
                System.out.println();
                total = total + roll;
            }
            System.out.println("Total: " + total);
        }
        else {
            System.out.println("Number of dice must be greater than zero");
        }

        scanner.close();

    }

    // display the ascii of dice

    static void printDie(int roll){

        String dice1 = """
                 -------
                |       |
                |   •   |
                |       |
                 -------
                """;

        String dice2 = """
                 -------
                | •     |
                |       |
                |     • |
                 -------
                """;

        String dice3 = """
                 -------
                | •     |
                |   •   |
                |     • |
                 -------
                """;

        String dice4 = """
                 -------
                | •   • |
                |       |
                | •   • |
                 -------
                """;

        String dice5 = """
                 -------
                | •   • |
                |   •   |
                | •   • |
                 -------
                """;

        String dice6 = """
                 -------
                | •   • |
                | •   • |
                | •   • |
                 -------
                """;

        switch(roll){
            case 1 -> System.out.println(dice1);
            case 2 -> System.out.println(dice2);
            case 3 -> System.out.println(dice3);
            case 4 -> System.out.println(dice4);
            case 5 -> System.out.println(dice5);
            case 6 -> System.out.println(dice6);
            default -> System.out.println("invalid roll");
        }


    }

}
