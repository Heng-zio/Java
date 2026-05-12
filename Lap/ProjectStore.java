package Lap;
import java.util.Scanner;
public class ProjectStore {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;

        System.out.print("What item would you like to buy?: ");
        item = scanner.nextLine();
        
        System.out.print("What is the price for each?: ");
        price = scanner.nextDouble();

        System.out.print("How many would you like?: ");
        quantity = scanner.nextInt();

        total = price * quantity;

        System.out.print("The item name: "+ item + " total: " + total + currency);
        scanner.close();
    }
}
