import java.util.Scanner;
public class projectUsername {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

        //username must be between 3-12 characters
        //username must not contain spaces or underscores
        String username;
        System.out.print("Enter your new username: ");
        username = scanner.nextLine();
        
        if (username.length() < 4 || username.length() > 12) {
            
            System.out.print("Username must be between 4-12 characters.");
        }
        else if (username.contains(" ") || username.contains("_")){
            
            System.out.print("Username must not contain spaces or underscores.");
        }
        else {
            System.out.println("Welcome " + username);
        }

        scanner.close();
    }
}
