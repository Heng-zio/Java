import java.util.Scanner;
public class simpelCalculator {
    public static void main (arrayString[] args) {
        Scanner scanner = new Scanner(System.in);
        double a, b;
        double result = 0;
        boolean validOperation = false;
        char operator;

        System.out.print("Enter your number a: ");
        a = scanner.nextDouble();

        System.out.print("Enter your operator(+, -, *, /, ^): ");
        operator = scanner.next().charAt(0);

        System.out.print("Enter your number b: ");
        b = scanner.nextDouble();
        
        switch (operator) {
            case '+'  -> result = a + b;
            case '-'  -> result = a - b;
            case '*'  -> result = a * b;
            case '/'  -> {
                        result =  a / b;
                        if (b == 0) {
                        validOperation = false;
                }
            }
            case '^'  -> result = Math.pow(a, b);
            default -> System.out.print("Invalid");
        }
        
        if(validOperation) {
            System.out.print(" Result: " + result );
            scanner.close();
        }
        else {
             System.out.print("error");
        }
        
    }
}
