package Lap;

public class test {
    public static void main(String[] args) {

        int ROUNDS = 100;
        int PLAYERS = 6;
        int[] shotCount = new int[PLAYERS];

        // Simulate 100 rounds
        for (int round = 1; round <= ROUNDS; round++) {
            // Each round: 6 players (one shot each)
            for (int p = 0; p < PLAYERS; p++) {
                // Roll barrel before each shot (0–5)
                int shot = (int)(Math.random() * 6);
                // 5 bullets, 1 empty chamber
                if (shot != 0) {
                    shotCount[p]++;
                }
            }
        }

        // Display result (exact format)
        System.out.println("Player 1 gets shot " + shotCount[0] + " / 100 times");
        System.out.println("Player 2 gets shot " + shotCount[1] + " / 100 times");
        System.out.println("Player 3 gets shot " + shotCount[2] + " / 100 times");
        System.out.println("Player 4 gets shot " + shotCount[3] + " / 100 times");
        System.out.println("Player 5 gets shot " + shotCount[4] + " / 100 times");
        System.out.println("Player 6 gets shot " + shotCount[5] + " / 100 times");
    }
}

