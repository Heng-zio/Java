package Lap;

//Remove duplicate characters (except whitespaces) of a given sentence. Make it not case-sensitive.
public class ch2_6 {
    public static void main (String[] args) {
      String text = "AB AbCE"; //input the text
      String result = ""; //Store final result
      for (int i = 0; i < text.length(); i++) { //loop follow by length if text
        String ch = "" + text.charAt(i); // take one character as String

        if (ch.equals(" ")) { //Check whitespace 
                result += ch; 
                continue;
            }
        if (result.toLowerCase().contains(ch.toLowerCase())) {  // Check duplicates ignoring case
                continue;
            }

        result += ch;
    }
    System.out.print(result);
}
}
