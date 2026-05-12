import java.util.ArrayList;
import java.util.List;

public class MathRandom {
    public static void main(arrayString[] args) {
        int rounds = 100;
        int players = 6;

        int[] aliveCounts = new int[players]; // Track how many times each player is alive

        for (int round = 1; round <= rounds; round++) {
            // Randomly place 5 bullets in 6 chambers
            List<Integer> chambers = new ArrayList<>();
            while (chambers.size() < 5) {
                int bullet = (int) (Math.random() * 6); // 0-5
                if (!chambers.contains(bullet)) {
                    chambers.add(bullet);
                }
            }

            // Check each player
            for (int player = 0; player < players; player++) {
                if (!chambers.contains(player)) {
                    aliveCounts[player]++; // Player survived
                }
            }
        }

        // Print results
        System.out.println("Survival count for each player after " + rounds + " rounds:");
        for (int player = 0; player < players; player++) {
            System.out.println("Player " + (player + 1) + " survived " + aliveCounts[player] + " times");
        }
    }
}
