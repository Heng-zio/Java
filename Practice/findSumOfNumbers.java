import java.util.Scanner;
public class findSumOfNumbers {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        //All of variables are declared here
        int numbers;
        int sum = 0; 
        int average;
        int count = 0;
        int numberInput;

        //Ark user how many numbers they want to add
        System.out.print("How many numbers do you want to add?");
        numberInput = scanner.nextInt();

        //Lopp thorugh the 
        for (int i = 0; i < numberInput; i++) {
        System.out.print("Please enter the numbers: ");
        numbers = scanner.nextInt();
        sum += numbers;
        count++;
    }
        average = sum / count;
        System.out.println("The sum of the numbers is: " + sum);
        System.out.println("The average of the numbers is: " + average);
    }
}
