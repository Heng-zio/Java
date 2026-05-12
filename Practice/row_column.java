import java.util.Scanner;

public class row_column {
    public static void main (arrayString[] args) {
        Scanner scanner = new Scanner(System.in);
        int rows;
        int columns;
        
            System.out.print("Enter the columns: ");
            columns = scanner.nextInt();
            System.out.print("Enter the rows: ");
            rows = scanner.nextInt();

            //scanner.next();

            System.out.print("Enter a symbol: ");
            char symbol = scanner.next().charAt(0);

        for (int i = 0; i <= rows; i++) {
            for (int j = 0; j <= columns; j++){
                System.out.print(symbol);
            }
            System.out.println("");

        }
        scanner.close();
    }
}
