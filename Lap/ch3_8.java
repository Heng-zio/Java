package Lap;
// (Game: locker puzzle) There are 50 lockers and 50 players. When the game starts, all the lockers are
// closed. As the players enter the building, the first player (P1) has to open every locker. Then the
// second player (P2) begins with the second locker (L2), and has to close every other locker (L2 to
// L50). Player P3 begins with the third locker (L3) and has to change (closes the locker if it was open,
// and open it if it was closed) every third locker (L3, L6, …). Player P4 begins with locker L4 and
// changes every fourth locker (L4, L8, …), and so on, until Player P50 changes L50.
public class ch3_8 {
    public static void main(String[] args) {
        // We have 50 lockers. false = closed, true = open
        boolean[] lockers = new boolean[50];

        // Each player takes a turn
        for (int player = 1; player <= 50; player++) {
            // Player toggles lockers that are multiples of their number
            for (int locker = player; locker <= 50; locker += player) { 
                lockers[locker - 1] = !lockers[locker - 1]; // change open to closed, closed to open
            }
        }

        // Show which lockers are open at the end
        int openCount = 0;
        System.out.println("Open lockers are:");

        for (int i = 0; i < lockers.length; i++) {
            if (lockers[i]) { // if locker is open
                System.out.print((i + 1) + " "); // print locker number
                openCount++;
            }
        }

        System.out.println("\nTotal number of open lockers: " + openCount);
    }
}

