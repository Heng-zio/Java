public class Printf {
    public void main (String[] args) {
        String name = "Mi Ly Heng";
        char firstLetter = 's';
        int ages = 30;
        double height = 60.5;
        boolean isEmployed = true;

        System.out.printf("Hello %s \n", name);
        System.out.printf("Your name start with a %c \n", firstLetter);
        System.out.printf("You are %d year old \n", ages);
        System.out.printf("You are %f inches tall\n", height);
        System.out.printf("You are an employed: %b", isEmployed);
    }
}
