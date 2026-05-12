import java.util.Random;
public class continue_break {
    public static void main (String [] args) {
        Random random = new Random();
        int number = random.nextInt(100);
        int i = 0;
        while (i < 10 ) {
            System.out.println( number + " Happy");
            // if (i == 5) {
            //     System.out.println( i + " Happy");
            //     break;
            // }
            i++;
            if (i == 5) {
                System.out.println( i + " Happy");
                continue;
            }

        }
    }
}
