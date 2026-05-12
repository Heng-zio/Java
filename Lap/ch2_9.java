package Lap;

// Ask the user to enter a sentence, then display the number of
// vowels, consonants, and special characters (excluding spaces)

import java.util.Scanner;

public class ch2_9 {
    public static void main (String[] args) {

        // Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Counters for vowels, consonants, and special characters
        int vowels = 0;
        int consonants = 0;
        int special_chars = 0;

        // Variable to store the sentence
        String sentence;

        // Prompt user to enter a sentence
        System.out.print("Please enter your sentence: ");
        sentence = scanner.nextLine().toLowerCase(); // convert sentence to lowercase

        // Loop through each character in the sentence
        for (int i = 0; i < sentence.length(); i++) {

            // Check if the character is a vowel
            if (sentence.charAt(i) == 'a' 
                || sentence.charAt(i) == 'e' 
                || sentence.charAt(i) == 'i' 
                || sentence.charAt(i) == 'o' 
                || sentence.charAt(i) == 'u') {
                vowels += 1;
            }

            // Check if the character is a consonant (a–z, excluding vowels)
            else if (sentence.charAt(i) > 'a' 
                    && sentence.charAt(i) < 'z') {
                consonants += 1;
            }

            // Ignore spaces
            else if (sentence.charAt(i) == ' ') {
                continue;
            }

            // Count all other characters as special characters
            else {
                special_chars += 1;
            }
        }

        // Display the results
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Special_chars: " + special_chars);

        // Close the scanner
        scanner.close();
    }
}
