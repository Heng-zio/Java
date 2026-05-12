import java.util.Scanner;
public class compoundInterestCalculator {
    public static void main () {
        Scanner scanner = new Scanner (System.in);
        double principal;
        double rate;
        int timeSompoounded;
        int years;
        double amount;

        System.out.print("Enter the principal amount: ");
        principal = scanner.nextDouble();

        System.out.print("Enter the interest rate(in %): ");
        rate = scanner.nextDouble() / 100;

        System.out.print("Enter the number of time compounded per year: ");
        timeSompoounded = scanner.nextInt();

        System.out.print("Enter the # of years: ");
        years = scanner.nextInt();

        amount = principal * Math.pow(1+rate / timeSompoounded,timeSompoounded * years);

        System.out.printf("The amount afther %d years is $%.2f",years,amount);

        scanner.close();
    }
}
