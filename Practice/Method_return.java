public class Method_return {
    public static void main (String [] args) {
        double result = square(3); 
        System.out.print(result);//square(3));
        System.out.println(" ");//square(3));
        System.out.print(cube(3));//square(3));
        System.out.println(" ");//square(3));
        System.out.println(getFullName("MI","LY HENG"));
        System.out.println(" ");
        
        int age = 20;

        if (ageCheck(age)) {
        System.out.println("You may sign up!");
        } else {
        System.out.println("You must be 18+ to sign up!");
        }
        //System.out.print(square(3));
    }

    static double square(double number) { return number * number; }
    static double cube(double number) { return number * number * number; }
    static String getFullName (String firstName, String lastName) { return firstName + " " +lastName; }
    static boolean ageCheck(int age) { return true;}
    //     if (age >= 18) { return true; }
    //     else { return false; }
    // }
}
