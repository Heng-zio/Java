import java.util.Scanner;
public class Condition {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        int ages;
        String name;
        boolean isStudent;

        System.out.print("Enter your name: ");
        name = scanner.nextLine();


        System.out.print("Enter your ages: ");
        ages = scanner.nextInt();

        System.out.print("Are you a student?: ");
        isStudent = scanner.nextBoolean();

        //group name
        if (name.isEmpty()){
            System.out.print("You didn't enter the name.\n");
        }
        else {
            System.out.print("Hi " + name + "\n");
        }
        //group student
        if (isStudent) {
            System.out.print("You are a student.\n");
        }
        else {
            System.out.print("You are not a student.\n");
        }
        //group ages
        if (ages == 18) {
            System.out.print("You are adult.\n");
        }
        else if (ages > 15) {
            System.out.print("You are younger.\n");
        }
        else if (ages > 60) {
            System.out.print("You are old.\n");
        }
        else {
            System.out.print("You are not confirm.\n");
        }
        scanner.close();
    }
}
