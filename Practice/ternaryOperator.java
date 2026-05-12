public class ternaryOperator {
    public static void main (String[] args) {
        //ternary operator ? = Return 1 of 2 values if a condition is true
        //variable = (condition) ? value_if_true : value_if_false;
        // Example : int number = 5;
        //System.out.println(number % 2 == 0 ? "Even" : "Odd");
        //int age = 20;
        // String category = age >= 18 ? "Adult" : "Minor";
        // System.out.println(category);

        // variable = (condition) ? ifTrue : ifFalse;

        // int score = 75;
        // String passOfFail = (score >= 60 ) ? "PASS" : "FAIL";
        // System.out.println(passOfFail);


        // This condition you ccan use text what you want to store in double quate 
        // int number = 3;

        // String evenOrOdd = (number % 2 == 0) ? "0" : "1";

        // int hours = 9;
        // String timeOfDay = (hours < 12) ? "A.M" : "P.M";

        int income = 60000;

        String value = (income < 100000) ? "Poor" : "Rice";

        System.out.println(value);

        System.out.println();

    }
}
