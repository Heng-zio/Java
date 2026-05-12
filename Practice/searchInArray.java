public class searchInArray {
    public static void main (String[] args) {
        int[] array = {1,2,3,4,5,6,7,8};
        int keySearch = 5;

        for (int i = 0; i < array.length; i++) {
            if (keySearch == array[i]) {
                System.out.print(i);
                break;
            }
        }
    }
}
