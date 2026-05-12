import java.util.Scanner;
public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        System.out.print("What is your gpa? ");
        double gpa = scanner.nextDouble();
        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("Your name is " + name);
        System.out.println("Your age is "+ age + " years old.");
        System.out.println("Your GPA is: " + gpa);
        if (isStudent) {
            System.out.println("Your are a student.");
        }
        else {
            System.out.println("Not a student.");
        }
        scanner.close();
    }
}