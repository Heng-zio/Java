public class twoMethodShareTheSameName {
    public static void main (String[] args) {


      //  System.out.print(add( 1 , 2 , 3, 5));
      String pizza = bakePizza("flat bread","mozzaralla", "pepperoni");
      System.out.print(pizza);


    }
    // static double add(double a, double b) {
    //     return a + b;
    // }
    // static double add(double a, double b, double c) {
    //     return a + b + c;
    // }
    // static double add(double a, double b, double c, double d) {
    //     return a + b + c + d;
    // }
    static String bakePizza(String bread) {
        return bread + "Pizza";
    }
     static String bakePizza(String bread, String cheese) {
        return cheese + " " + bread + " Pizza";
    }
    static String bakePizza(String bread, String cheese, String topping) {
        return topping + " " +cheese + " " + bread + " Pizza";
    }
}
