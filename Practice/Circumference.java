import java.util.Scanner;
public class Circumference {
    public static void main (String[] args) {
    Scanner scanner = new Scanner(System.in);
   
    double radius;
    double circumference;
    double area;
    double volume;
    System.out.print("Enter the radius: ");
    radius = scanner.nextDouble();

    circumference = 2 * Math.PI * radius;
    area = Math.PI * Math.pow(radius,2);
    volume = (4.0/3.0) * Math.PI * Math.pow(radius,3);

    System.out.printf("The circumference is: %.2f cm \n" , circumference);
    System.out.printf("The area is: %.2f cm2 \n" , area);
    System.out.printf("The volume is: %.2f cm3 \n" , volume);
    scanner.close();
    }
}
