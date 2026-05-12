import java.util.Scanner;
public class madLibGame {
    public static void main (String[] args) {
        Scanner scanner = new Scanner (System.in);
        String adj1;
        String noun1;
        String adj2;
        String verb1;
        String adj3;

        System.out.print("Enter adj(desciption): ");
        adj1 = scanner.nextLine();
        System.out.print("Enter a noun (animal or person): ");
        noun1 = scanner.nextLine();
        System.out.print("Enter an adj (description): ");
        adj2 = scanner.nextLine();
        System.out.print("Enter a verb end with -ing (action): ");
        verb1 = scanner.nextLine();
        System.out.print("Enter an adj (describtion): ");
        adj3 = scanner.nextLine();

        System.out.print("Today I went to a " + adj1 + "zoo.");
        System.out.print("In an exhibit, I saw a " + noun1 + ".");
        System.out.print(noun1 + "Was" + adj2 + " and " + verb1 + "!");
        System.out.print("I was " + adj3 + "!");

        scanner.close();
    }
}
