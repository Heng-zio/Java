import java.util.Scanner;

/**
 * Math Quiz Program
 * -----------------
 * This program asks the user 5 random math questions using two integers (10-20) 
 * and four operations: +, -, *, /. If the result is a floating-point number, 
 * it is rounded to 2 decimal places. The program keeps score and shows a 
 * summary of the user's answers at the end.
 */
public class ch5_7 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int score = 0;

        // Arrays to store questions, correct answers, user answers, and correctness
        String[] questions = new String[5];
        double[] correctAnswers = new double[5];
        double[] userAnswers = new double[5];
        boolean[] isCorrect = new boolean[5];

        // Generate 5 questions
        for (int i = 0; i < 5; i++) {
            int num1 = (int)(Math.random() * 11) + 10; // Random number 10-20
            int num2 = (int)(Math.random() * 11) + 10;
            int operation = (int)(Math.random() * 4); // 0: +, 1: -, 2: *, 3: /

            char operator = ' ';
            double result = 0;

            // Calculate result based on operation
            switch (operation) {
                case 0: operator = '+'; result = num1 + num2; break;
                case 1: operator = '-'; result = num1 - num2; break;
                case 2: operator = '*'; result = num1 * num2; break;
                case 3: 
                    operator = '/'; 
                    result = (double) num1 / num2; 
                    result = Math.round(result * 100.0) / 100.0; // Round to 2 decimal places
                    break;
            }

            // Ask user for answer
            System.out.print("Question " + (i + 1) + ": What is " + num1 + " " + operator + " " + num2 + "? ");
            double answer = input.nextDouble();

            // Store details
            questions[i] = num1 + " " + operator + " " + num2;
            correctAnswers[i] = result;
            userAnswers[i] = answer;

            // Check correctness
            if (answer == result) {
                score++;
                isCorrect[i] = true;
            } else {
                isCorrect[i] = false;
            }
        }

        // Display final score and detailed summary
        System.out.println("\nYou got " + score + " correct answers out of 5.\n");
        System.out.println("Details:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Question " + (i + 1) + ": " + questions[i] + " = " + userAnswers[i] + " ");
            if (isCorrect[i]) {
                System.out.println("Correct.");
            } else {
                System.out.println("Incorrect. The correct answer is " + correctAnswers[i]);
            }
        }

        input.close();
    }
}