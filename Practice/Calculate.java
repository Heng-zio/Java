import java.util.Scanner;
public class Calculate {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        double width;
        double height;
        double area;
        System.out.print("Enter width: ");
        width = scanner.nextDouble();
        System.out.print("Enter height: ");
        height = scanner.nextDouble();
        
        area = width * height;

        System.out.print("Result: " + area + "cm2");

        scanner.close();
    }
}
