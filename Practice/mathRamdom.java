public class mathRamdom {
    // 0.0 <= Match.random() < 1.0
    //result range: minimum 0.0 and maximum 0.99999999999
    //int random = (int) (Math.random() * 10)
    //Key idea min t0 max -> multiply by (max-min+1) 
    public static void main (arrayString[] args) {
        int i = 1;
        int count = 0;
        System.out.print("Gun has 5 bullet :\n");
        
        while (i <= 6) {
            int bullet = (int) (Math.random() * 6);

            for ( int j = 0; j <= 6 ; j++) {
                if (bullet == count)
                    count ++;
                }
                 if (count == 2) {

                     System.out.println("Player: "+ i +" Shoted: dead");
                 }
                 else {

                     System.out.println("Player: "+ i +" Shoted: "+ bullet);
                 }
            
            i++;
        }
        
    }
}
