// 1. (Guess the capitals) Ten countries and their capital cities are stored in a HashMap. Write a program
// that asks the user to answer all the capital cities and displays the total correct count. The user’s
// answer is not case-sensitive. Here is a sample run:
// What is the capital city of Cambodia? Phnom Pehn Enter
//  Your answer is correct

import java.util.HashMap;
import java.util.Scanner;

public class Ch8_1 {
    public static void main(String[] args) {
        HashMap<String, String> data = new HashMap<>();
        Scanner input = new Scanner(System.in);
        int correctCount = 0;

        // add data to hash map
        data.put("Cambodia", "Phnom Penh");
        data.put("Indonesia", "Jakarta");
        data.put("China", "Beijing");
        data.put("Japan", "Tokyo");
        data.put("France", "Paris");
        data.put("Germany", "Berlin");
        data.put("Italy", "Rome");
        data.put("Canada", "Ottawa");
        data.put("Egypt", "Cairo");
        data.put("Brazil", "Brasilia");

        //use foreach loop to loop through hash_map
        for (String country : data.keySet()) {
             //ask the user to guess the country
            System.out.print("What is the capital city of " + country + "? ");
            String userAnswer = input.nextLine();
            //ignore case-sensitive and check condition the captal city (true or false)
            if (userAnswer.equalsIgnoreCase(data.get(country))) {
                System.out.println(" Your answer is correct");
                correctCount++;
            } else {
                System.out.println(" The correct answer should be " + data.get(country));
            }
        }

        System.out.println("\nThe correct count is " + correctCount + ".");
        input.close();
    }
}