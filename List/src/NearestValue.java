import java.util.TreeMap;

public class NearestValue {
    public static void main(String[] args){
        TreeMap<Integer,String> map = new TreeMap<>();
        int target =18;
        map.put(10,"a");
        map.put(8,"b");
        map.put(20,"c");

        Integer floor = map.floorKey(target);
        Integer ciel = map.ceilingKey(target);

        System.out.println(target-floor < ciel - target ? floor : ciel);

    }
}
