public class nestedCondition {
    public static void main() {
      boolean isStudent = true;
      boolean isSenior = false;
      double price = 9.99;
      
      if (isStudent) {
        
        if (isSenior) {
          System.out.print("You get a senior discount of 20% \n");
          price *= 0.7;
        }
        else {
          System.out.print("You get a student discound of 10% \n");
        }
        price *= 0.9;
      } 
      else {

      if (isSenior) {
        System.out.print("You get a senior discount of 20%: ");
        price *=  0.8;
      }
      else {
        price *= 1;
      }
        
      }

      System.out.print("The price of a ticket is: $" + price);
    }
}
