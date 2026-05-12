package Lap;

public class Ch4_4 {
    public static void main(String[] args) {

        int[][] A = {
            {1, 3},
            {13, 15, 17}
        };

        int[][] B = {
            {1, 3},
            {5, 7},
            {9, 11},
            {13, 15, 17}
        };

        boolean isSubset = true;

        // Loop through each row in A
        for (int i = 0; i < A.length; i++) {
            boolean found = false;
 
            // Compare with each row in B
            for (int j = 0; j < B.length; j++) {

                // Check if two rows are equal
                if (sameRow(A[i], B[j])) {
                    found = true;
                    break;
                }
            }

            // If one row not found, A is not a subset
            if (!found) {
                isSubset = false;
                break;
            }
        }

        System.out.println("Is {1, 3},{13, 15, 17} subset of {1, 3},{5, 7},{9, 11},{13, 15, 17} ?" + "\n" +isSubset);
    }

    // Method to compare two rows
    static boolean sameRow(int[] r1, int[] r2) {
        if (r1.length != r2.length)
            return false;

        for (int i = 0; i < r1.length; i++) {
            if (r1[i] != r2[i])
                return false;
        }
        return true;
    }
}
