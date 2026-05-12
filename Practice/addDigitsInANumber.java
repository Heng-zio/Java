import java.util.Scanner;
public class addDigitsInANumber {
    public static void main (String[] args){
    Scanner scanner = new Scanner(System.in);
    //All of variables are declared here
    int numbers ;
    int sum = 0;
    //Ask user to enter a number
    System.out.print("Please enter your number: ");
    numbers = scanner.nextInt();
    while (numbers > 0) {
        //Get the last digit by modulo 10 and add it to the sum
        sum = sum + (numbers % 10);

        //Remove the last digit by dividing the number by 10
        numbers = numbers / 10;
    }
    //print the sum of the digits in the number
    System.out.println("The sum of the digits in the number is: " + sum);
    }
}
