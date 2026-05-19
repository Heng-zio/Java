import java.util.Scanner;

class Calculator {
    // Fields
    double num1;
    char operator;
    double num2;

    // Constructor
    public Calculator(double num1, char operator, double num2) {
        this.num1 = num1;
        this.operator = operator;
        this.num2 = num2;
    }

    // Methods for arithmetic operations
    public void add() {
        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
    }

    public void subtract() {
        System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
    }

    public void multiply() {
        System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
    }

    public void divide() {
        if (num2 != 0) {
            System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
        } else {
            System.out.println("Error: Division by zero!");
        }
    }

    public void power() {
        System.out.println(num1 + " ^ " + num2 + " = " + Math.pow(num1, num2));
    }

    public void modulo() {
        System.out.println(num1 + " % " + num2 + " = " + (num1 % num2));
    }

    // Method to calculate based on operator
    public void calculate() {
        switch (operator) {
            case '+':
                add();
                break;
            case '-':
                subtract();
                break;
            case '*':
                multiply();
                break;
            case '/':
                divide();
                break;
            case '^':
                power();
                break;
            case '%':
                modulo();
                break;
            default:
                System.out.println("Invalid operator!");
        }
    }
}

// Test Program
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // User input
        System.out.print("Enter number1, operator and number2 separated by a space: ");
        double num1 = input.nextDouble();
        char operator = input.next().charAt(0);
        double num2 = input.nextDouble();

        // Create Calculator object
        Calculator calc = new Calculator(num1, operator, num2);

        // Perform calculation
        calc.calculate();

        input.close();
    }
}