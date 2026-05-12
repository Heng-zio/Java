package Lap;
    /*(Assign grades) Ask the user to enter 
five scores separated by a space in one 
line, and then assigns
grades based on the following scheme:
The grade is A if score is >= 90.
The grade is B if 90 > score >= 80.
The grade is C if 80 > score >= 70.
The grade is D if 70 > score >= 60.
The grade is F otherwise. */
import java.util.Scanner;
public class ch3_4 {
 {
        Scanner scanner = new Scanner(System.in);

        // Ask user to enter five scores in one line
        System.out.print("Enter five scores separated by space: ");

        // Read five integers directly
        for (int i = 0; i < 5; i++) {
            int score = scanner.nextInt();
            char grade;

            if (score >= 90) {  //Chenk the score
                grade = 'A';
            } else if (score >= 80) {
                grade = 'B';
            } else if (score >= 70) {
                grade = 'C';
            } else if (score >= 60) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            System.out.println("Score is " + score + " and Grade is " + grade);
        }

        scanner.close();
    }
}

