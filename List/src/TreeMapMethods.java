import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapMethods {
    public static void main(String[] args){
        TreeMap<Integer,String> map = new TreeMap<>(Collections.reverseOrder());
        map.put(3,"java");
        map.put(2,"ruby");
        map.put(5,"python");
        map.put(1,"c++");
        map.put(9,"php");
        map.put(7,"c#");

        System.out.println(map);
        map.pollFirstEntry();
        map.pollLastEntry();
        System.out.println (map.keySet());

        //iteration
        for(Map.Entry<Integer,String> e : map.entrySet()){
            System.out.println(e.getKey() +"="+ e.getValue());
        }
        //RangeMap
       System.out.println(map.subMap(7,3));

    }
}
