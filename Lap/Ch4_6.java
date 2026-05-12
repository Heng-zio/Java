package Lap;

public class Ch4_6 {
    public static void main(String[] args) {
        // Array of points represented as {x, y}
        double[][] points = {
            {-1,  0}, 
            {-1, -1}, 
            {4,   1}, 
            {2, 0.5},
            {3.5, 2}, 
            {3, 1.5}, 
            {-1.5,4}, 
            {5.5, 4}
        };

        // Variables to store the maximum distance and the indices of the two farthest points
        double maxDistance = 0;
        int firstPointIndex = 0;
        int secondPointIndex = 0;

        // Compare every pair of points
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                double xDifference = points[j][0] - points[i][0];
                double yDifference = points[j][1] - points[i][1];

                // Calculate the distance between points[i] and points[j]
                double distance = Math.sqrt(xDifference * xDifference + yDifference * yDifference);

                // Update maximum distance if this distance is greater
                if (distance > maxDistance) {
                    maxDistance = distance;
                    firstPointIndex = i;
                    secondPointIndex = j;
                }
            }
        }

        // Display the two farthest points and their distance
        System.out.println("The two farthest points are:");
        System.out.println("(" + points[firstPointIndex][0] + ", " + points[firstPointIndex][1] + ")");
        System.out.println("(" + points[secondPointIndex][0] + ", " + points[secondPointIndex][1] + ")");
        System.out.println("Distance = " + maxDistance);
    }
}
