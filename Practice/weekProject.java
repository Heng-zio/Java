import java.util.Scanner;
public class weekProject {
    public static void main (String [] args) {
    //Using switch case
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter your day: ");
    String day = scanner.nextLine();
    switch (day.trim()) {
        // case "Monday" -> System.out.println("It is a weekday.");   // This sight -> mean to do something
        // case "Tuesday" -> System.out.println("It is a weekday.");
        // case "Wednesday" -> System.out.println("It is a weekday.");
        // case "Thursday" -> System.out.println("It is a weekday.");
        // case "Friday" -> System.out.println("It is a weekday.");
        // case "Saturday" -> System.out.println("It is a weekend.");
        // case "Sunday" -> System.out.println("It is a weekend.");
        // default -> System.out.println( day + " is not a day.");
        case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> System.out.println("It is a weekday.");
        case "Saturday" , "Sunday"-> System.out.println("It is a weekend.");
        default -> System.out.println( day + " is not a day.");
    }
    scanner.close();
    }
}
