import java.util.Scanner;

public class whileLoop {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        String response="";

        while (!response.equals("Q")){
            System.out.print("Enter your imagine a character in your mind: ");
            response = scanner.nextLine().toUpperCase();
        }   
        
        System.out.print("You had quit the game. ");

        // while (name.isEmpty()) {
        //     System.out.print("Enter your name ");
        //     name = scanner.nextLine();
        //     //System.out.print("Please enter your name again");
        // }
    scanner.close();
     }
}
