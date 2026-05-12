import java.util.Scanner;
public class Weight_conversion_program {
    public static void main (arrayString[] args) {
        //Weight converesion program
        Scanner scanner = new Scanner(System.in);
        
        double weight;
        double newWeight;
        int choice;
        System.out.println("Weight conversion Program");
        System.out.println("1:convert lbs to kgs");
        System.out.println("2:convert kgs to lbs");

        System.out.print("Choise an option:");
        choice = scanner.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Enter the weight lbs to kgs: ");
                weight = scanner.nextDouble();
                newWeight = weight * 0.453592;
                 System.out.printf("Your weight: %.2f" , newWeight);
                break;
        
            case 2:
                System.out.print("Enter the weight kgs to lbs: ");
                weight = scanner.nextDouble();
                newWeight = weight * 2.204623;
                 System.out.printf("Your weight: %.2f" , newWeight);
                break;
            default:
                System.out.print("Invalid choice");
        }
        
        scanner.close();
    }
}
