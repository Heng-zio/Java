import java.util.Scanner;
public class bankingProgram {
     
    static Scanner scanner = new Scanner(System.in);

    public static void main (String [] args) {
        //Java banking progream for beginners

        //Declare varaibles
        double balance = 20;
        boolean isRunning = true;
        int choice;

        

        while (isRunning) {
        System.out.println("$$$$$$$$$$$$$$$");
        System.out.println("BANKING PROGRAM");
        System.out.println("$$$$$$$$$$$$$$$");
        System.out.println("1.Show Balance");
        System.out.println("2.Deposit");
        System.out.println("3.Withdraw");
        System.out.println("4.Exit");
        System.out.println("$$$$$$$$$$$$$$$");
        
        System.out.print("Enter your choise (1-4): ");
        choice = scanner.nextInt();

        switch (choice) {
            case 1 -> showBalance(balance);
            case 2 -> balance += deposit();   
            case 3 -> balance = balance - withdraw(balance);
            case 4 -> isRunning = false; 
        }
    }
        System.out.println("*****************************");
        System.out.println("Thank you! Have a nice day!");
        System.out.println("*****************************");
        scanner.close();
    }
    static void showBalance(double balance) {
        System.out.printf("$%.2f", balance);
        System.out.println(" ");

    } 
    static double deposit( ) {
    double amount;

    System.out.print("Enter an amont to be deposited: ");
    amount = scanner.nextDouble();
    if (amount < 0) {
        System.out.print("Amount can be negative.");
        return 0;
    }
    else return amount;
}
static double withdraw(double balance) {
    double amount;
    System.out.print("Enter amount to be withdraw: ");
    amount = scanner.nextDouble();

    if (amount > balance) {
        System.out.println("Insufficient funs");
        return 0;
    }
    else if (amount < 0) {
        System.out.println("Amount can't be negative");
        return 0;
    }
    else{
        return amount;
    }

    }
}
