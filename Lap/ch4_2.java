package Lap;
// Iterate over a 2D array diagonally right up:
// 1 
// 5 2 
// 9 6 3 
// 13 10 7 4 
// 14 11 8 
// 15 12 
// 16
public class ch4_2 {
    public static void main(String[] args) {
        int m = 4, n = 4;
        // m = 4 → number of rows
        // n = 4 → number of columns
        int[][] M = {
                        {1,   2,   3,    4},
                        {5,   6,   7,    8},
                        {9,   10,  11,   12},
                        {13,  14,  15,   16}
                                            };

        System.out.println("Iterate over a 2D array diagonally right up:");

        // Step 1: Diagonals starting from first column
        for (int k = 0; k <= m - 1; k++) { //[0][],
            int i = k; //row index          [1][0],[0][1]
            int j = 0; //coloum index
            while (i >= 0) {
                System.out.print(M[i][j] + " ");
                i--;
                j++;
            }
            System.out.println();
        }

        // Step 2: Diagonals starting from bottom row (excluding first column)
        for (int k = 1; k <= n - 1; k++) {
            int i = m - 1;
            int j = k;
            while (j <= n-1) {
                System.out.print(M[i][j] + " ");
                i--;
                j++;
            }
            System.out.println();
        }
    }
}


