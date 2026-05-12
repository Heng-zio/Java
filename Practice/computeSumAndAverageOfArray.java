import java.util.Scanner;
public class computeSumAndAverageOfArray {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number; //Ask usuer how many time they want add number
        
        System.out.print("How many digit you want to input?: ");
        number = scanner.nextInt();
        int sum = 0; 
        double average; 
        int [] numbers = new int[number];
    for (int i = 0; i < number; i++) {
        System.out.print("Enter the number:");
        numbers[i] = scanner.nextInt(); //numbers[i] because it array need to input a single value
        sum += numbers[i]; //find the result of sum
    }
        average = (double) sum / numbers.length; //find the average
        System.out.println("Result of sum: " + sum);
        System.out.println("Result of average: " + average);
    }
}
