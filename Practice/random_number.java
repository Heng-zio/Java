import java.util.Random;
import java.util.Scanner;

public class random_number {

    public static void main(arrayString[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int guess;
        int attempts = 0;
        int randomNumber = random.nextInt(1,11);

        System.out.println("Number Guessing Game");
        System.out.println("Guess a number between 1-10: ");
        
        do {
            System.out.print("Enter the guess number: ");
            guess = scanner.nextInt();
            attempts ++;
            
        }while (guess != randomNumber);
        
        System.out.println("The amount of attempts is : " + attempts);
        scanner.close();
    }
}