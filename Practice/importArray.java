import java.util.Arrays; //For use function in array
public class importArray {
    public static void main (String[] args) {
        String[] fruits = {"Apple","Orange","Kivi","Coconut"};
        Arrays.sort(fruits); //use it so sort order array
        //Arrays.fill(fruits,"Pineapple");
        for (String fruit : fruits) { //Enhance loop
            System.out.println(fruit);
        }
    }
}
