import java.util.Scanner;
public class assignValuetoArray {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size;
        String [] fruits; 

        System.out.print("How many fruits do you have ?: "); //input size of array
        size = scanner.nextInt();
        
        scanner.nextLine(); //for clear buffer

        fruits = new String[size]; //assign size to array
        

        for (int i = 0; i < fruits.length; i ++) { //loop 0 until fruits.length
            System.out.print("Enter the fruits: ");
            fruits[i] = scanner.nextLine(); //input
        }

        for (String fruit : fruits) { //enchance loop
            System.out.println(fruit); //print value
        }
        scanner.close();
    }
}
