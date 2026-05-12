import java.util.HashMap;

public class practice {
    public static void main(String[] args) {

        HashMap<String, Double> map = new HashMap<>();

        map.put("heng", 12.0);
        map.put("Na", 12.0);

        System.out.println(map);
        System.out.println(map.get("heng"));
        System.out.println(map.containsKey("heng"));
        System.out.println(map.containsValue(12.0));
        System.out.println(map.size());
    }
}