package Lap;
// (Check Valid Password) Some websites impose certain rules for passwords. Suppose the rules are:
// • A password must have exactly 8 characters.
// • A password must consist of both digits and letters, but no spaces or special characters.
// • A password must always start with a digit.
// • A password must contain at least one uppercase letter.
import java.util.Scanner;
public class ch2_8 {
    public static void main (String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        // Check rules
        boolean hasExactly8Chars = password.length() == 8;   // must be 8 chars
        boolean hasUpperCase = false;                       // must contain uppercase
        boolean hasLowerCase = false;                       // must contain lowercase
        boolean hasDigit = false;                           // must contain digit
        boolean startWithDigit = Character.isDigit(password.charAt(0)); // must start with digit
        boolean onlyLettersAndDigits = true;                // no special chars allowed

        // Scan each character
        for (int i = 0; i < password.length(); i++) {
            
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpperCase = true;

            } else if (Character.isLowerCase(ch)) {
                hasLowerCase = true;

            } else if (Character.isDigit(ch)) {
                hasDigit = true;
                
            } else {
                onlyLettersAndDigits = false; // invalid char found
            }
        }

        // Final validation
        if (hasExactly8Chars 
            && hasUpperCase 
            && hasLowerCase 
            && hasDigit 
            && startWithDigit 
            && onlyLettersAndDigits) 
        {
            System.out.println("Valid password");
        } else {
            System.out.println("Invalid password");
        }

        scanner.close();
    }
}
