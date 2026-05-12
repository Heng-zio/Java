import java.util.Random;
import java.util.Scanner;
public class diceRollerProgram {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in); // call input
        Random random = new Random (); // call random number
        int numOfDice;
        int total = 0;

        System.out.print("Enter the # of dice to roll: ");
        numOfDice = scanner.nextInt(); //for user input the number

        if (numOfDice > 0) { // to check user must be input number of dice > 0

            for (int i = 0; i < numOfDice; i++) {   // to loop from 0 until number of dice
                int roll = random.nextInt(1,7); // random from 1 to 6
                printDie(roll);
                System.out.println("You rolled: " + roll);
                total += roll; //to total all of roll
            }
            System.out.println("Total: " + total);

        }
        else {
            System.out.println("# of dice must be greater than 0"); //if useer input the number <= 0
        }




        scanner.close();
    }

    static void printDie(int roll) { // this fuction to display the dice
        String dice1 = """
                 -------
                |       |
                |   O   |
                |       |
                 -------
                """ ;
        String dice2 = """
                 -------
                | O     |
                |       |
                |     O |
                 -------
                """ ;
        String dice3 = """
                 -------
                | O     |
                |   O   |
                |     O |
                 -------
                """ ;
        String dice4 = """
                 -------
                | O   O |
                |       |
                | O   O |
                 -------
                """ ;
        String dice5 = """
                 -------
                | O   O |
                |   O   |
                | O   O |
                 -------
                """ ;
        String dice6 = """
                 -------
                | O   O |
                | O   O |
                | O   O |
                 -------
                """ ;
        switch (roll) { //this switch to show the dice from 1 to 6
                case 1 ->  System.out.print(dice1);
                case 2 ->  System.out.print(dice2);
                case 3 ->  System.out.print(dice3);
                case 4 ->  System.out.print(dice4);
                case 5 ->  System.out.print(dice5);
                case 6 ->  System.out.print(dice6);
            default -> System.out.print("Invalid roll.");
        }
    }
}
