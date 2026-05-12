public class stringMethod {
    public static void main (String[] args) {
        String name = "Password";
        // int length = name.length(); //Use for find the length of the whole text
        // char letter = name.charAt(0); //Use to capture the text by using index
        // int index = name.indexOf(" "); //Use for find the space
        // int lastIndex = name.lastIndexOf(" "); //Use for find the last space

        // name = name.toUpperCase(); 
        // name = name.toLowerCase();
        // name = name.trim(); //Use for remove uncessary space like the space around the text
        // name = name.replace("H","L"); //Use to replace a text
       //System.out.print(name.isEmpty()); use for empty text in condition

        //System.out.println(name);
        // System.out.println(length);
        // System.out.println(letter);

    //This point for checking the empty text in Srting
    //     if (name.isEmpty()){
    //         System.out.print("It is empty.");
    //     }
    //     else {
    //         System.out.print("Not empty.");
    //     }
    // }

    //This point for findign the contains space
    //     if (name.contains(" ")) {
    //         System.out.print("Your name contains a space.");
    //     }
    //     else {
    //         System.out.print("Your name doesn't contain any speaces.");
    //     }

    //This point use for finding the equal text like the same text
    // if (name.equals("password")) {
    //     System.out.println("Your name can't be passowrd.");
    // }
    // else {
    //     System.out.println("Hello " + name);
    // }

    //This point use equalsIgnoreCase for accept the text contains upperCase(Passord equal to passowrd)
    if (name.equalsIgnoreCase("password")) {
        System.out.println("Your name can't be passowrd.");
    }
    else {
        System.out.println("Hello " + name);
    }

    }
}
